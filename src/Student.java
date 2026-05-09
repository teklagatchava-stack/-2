public class Student extends Person {
    String courseName;

    public Student(String name, int age, String courseName) {
        super(name, age);
        this.courseName = courseName;
    }

    public void printStudentInfo() {
        System.out.println("სახელი: " + name);
        System.out.println("ასაკი: " + age);
        System.out.println("კურსი: " + courseName);
    }
}