public class MyHashMap<K,V> {
    int capacity = 12;
    double threshold = 0.75;
    private Node<K,V>[] table;
    private int size = 0;

    public MyHashMap(int c, double t){
        capacity = c;
        threshold = t;
        table = new Node [capacity];
    }

    public MyHashMap() {
        table = new Node [capacity];
    }

    public MyHashMap(int c) {
        capacity = c;
        table = new Node [capacity];
    }

    public int index(K key) {
        int hashed = key.hashCode() & (capacity-1);
        System.out.println("The key " + key + " should go to index " + hashed);
        return hashed;
    }

    public V put(K key, V value) {
        Node insert = new Node(key, value);
        size++;
        int index = index(key);
        if (table[index] != null) {
            Node cur = table[index];
            while(cur.getNextNode()!=null) {
                cur = cur.getNextNode();
            }
            if(cur.getKey().equals(key)) {
                cur.setValue(value);
            } else {
                cur.setNextNode(insert);
            }
            if (size >= threshold * capacity) {
                resize();
            }

        } else {
            table[index] = insert;
        }

        return value;
    }

    V get(K key) {
        int index = index(key);
        Node<K, V> cur = table[index];
        while(!cur.getKey().equals(key) || cur.getNextNode() != null){
            if(cur.getKey().equals(key)) {
                return cur.getValue();
            }
            else {
                cur = cur.getNextNode();
            }
        }
        if (cur.getKey().equals(key)) {
            return cur.getValue();
        }
       return null;
    }

    V remove(K key) {
        int index = index(key);
        Node<K, V> cur = table[index];
        Node<K, V> prev = null;

        if(cur == null){
            return null;
        }
        while (cur != null) {
            if (cur.getKey().equals(key)) {
                if (prev == null) {
                    table[index] = cur.getNextNode();
                } else {
                    prev.setNextNode(cur.getNextNode());
                }
                size--;
                return cur.getValue();
            }
           prev = cur;
            cur = cur.getNextNode();
        }
        return null;
    }

    boolean containsKey(K key) {
        int index = index(key);
        Node<K, V> cur = table[index];
        if(cur == null) {
            return false;
        } else {
            while (cur != null) {
                if(cur.getKey().equals(key)){
                    return true;
                }
                cur = cur.getNextNode();
            }
        }
        return false;
    }

    boolean containsValue(V value) {
        for(int i = 0; i < capacity; i++) {
            Node<K, V> cur = table[i];
            while (cur != null) {
                if (cur.getValue().equals(value)) {
                    return true;
                }
                cur = cur.getNextNode();
            }
        }
        return false;
    }

    int size() {
        return size;
    }
    boolean isEmpty() {
        if (size == 0) {
            return true;
        }
        return false;
    }
    void clear() {
        table = new Node [capacity];
        size = 0;
    }

    V getOrDefault(K key, V defaultValue) {
        int index = index(key);
        Node<K, V> cur = table[index];
        if(cur == null) {
            return defaultValue;
        } else {
            while (cur != null) {
                if (cur.getKey().equals(key)) {
                    return cur.getValue();
                }
                cur = cur.getNextNode();
            }
        }
        return defaultValue;
    }

    V putIfAbsent(K key, V value) {
        int index = index(key);
        Node<K, V> cur = table[index];
        if (cur == null) {
            table[index] = new Node<K,V> (key, value);
            size++;
            if (size >= threshold * capacity) {
                resize();
            }
            return value;
        } else {
            while (cur != null) {
                if(cur.getKey().equals(key)){
                    return cur.getValue();
                }
                cur = cur.getNextNode();
            }
        }
        return value;
    }


    boolean remove(K key, V value) {
        int index = index(key);
        Node<K, V> cur = table[index];

        if(cur.getKey().equals(key) && cur.getValue().equals(value)){
            table[index] = cur.getNextNode();
            size--;
            return true;
        }
        Node<K, V> prev = cur;
        while (prev != null && prev.getNextNode() != null) {
            if (prev.getNextNode().getKey().equals(key) || prev.getNextNode().getValue().equals(value)) {
                Node<K, V> target = prev.getNextNode();
                prev.setNextNode(target.getNextNode());
                size--;
                return true;
            }
            prev = prev.getNextNode();
        }
        return false;
    }

    V replace(K key, V value) {
        int index = index(key);
        Node<K, V> cur = table[index];
        if(cur == null) {
            return null;
        } else {
            while (cur != null) {
                if (cur.getKey().equals(key)) {
                    V temp = cur.getValue();
                    cur.setValue(value);
                    return temp;
                }
                cur = cur.getNextNode();
            }
        }
        return null;
    }
    boolean replace(K key, V oldValue, V newValue) {
        int index = index(key);
        Node<K, V> cur = table[index];
        if(cur == null) {
            return false;
        } else {
            while (cur != null) {
                if (cur.getKey().equals(key) && cur.getValue().equals(oldValue)) {;
                    cur.setValue(newValue);
                    return true;
                }
                cur = cur.getNextNode();
            }
        }
        return false;
    }

    void resize() {
        int oldCapacity = capacity;
        capacity = capacity * 2;
        Node<K,V>[] oldTable = table;
        table = new Node[capacity];
        size = 0;

        for(int i = 0; i<oldCapacity; i++) {
            Node<K,V> cur = oldTable[i];
            while (cur != null) {
                put(cur.getKey(), cur.getValue());
                cur = cur.getNextNode();
            }
        }

    }

}
