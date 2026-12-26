public class Demo21 {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.name = "Mahi";
        s1.age = 20;
        s1.rollNum = 101;
        s1.college = "Global";
        s1.CGPA = 8.2;

        s2.name = "Mahak";
        s2.age = 20;
        s2.rollNum = 102;
        s2.college = "Home Science";
        s2.CGPA = 8.0;

        s1.markAttendence();
        s2.markAttendence();

        s1.print();
        s2.print();
    }   
}
class Student {
    String name;
    int age;
    int rollNum;
    String college;
    double CGPA;

    void markAttendence() {
        System.out.println("Attendance marked by " + name);
    }

    void print(){
        System.out.println(name + " " + age + " " + rollNum + " " + college + " " + CGPA);
    }

}