//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Student blake = new Student("Blake",5223);
        Student kiley = new Student("Kiley",123);
        Student stoica = new Student("Stoica",842);
        Student scott = new Student("Scott",132991);
        Student amelia = new Student("Amelia",9);
        Student amelia2 = new Student("AmeliaV2",93);
        Student amelia3 = new Student("AmeliaV3",19);
        Student amelia4 = new Student("AmeliaV4",923);
        Student amelia5 = new Student("AmeliaV5",99);
        Student amelia6 = new Student("AmeliaV6",44449);
        Student amelia7 = new Student("AmeliaV7",3882);
        Student amelia8 = new Student("AmeliaV8",123553);

        Student fake = new Student("FAKE", 87654);


        MyHashMap<Integer,Student> myHashMap = new MyHashMap<>();

        System.out.println("test");
        System.out.println(myHashMap.isEmpty());

        myHashMap.put(blake.getStudentID(),blake);
        myHashMap.put(kiley.getStudentID(),kiley);
        myHashMap.put(stoica.getStudentID(),stoica);
        myHashMap.put(scott.getStudentID(),scott);
        myHashMap.put(amelia.getStudentID(),amelia);
        myHashMap.put(amelia2.getStudentID(),amelia2);


        myHashMap.put(amelia4.getStudentID(),amelia4);
        myHashMap.put(amelia5.getStudentID(),amelia5);
        myHashMap.put(amelia6.getStudentID(),amelia6);
        myHashMap.put(amelia7.getStudentID(),amelia7);
        myHashMap.put(amelia8.getStudentID(),amelia8);

        System.out.println(myHashMap.containsKey(amelia5.getStudentID()));
    }
}