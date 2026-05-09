public class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void printInfo() {
        System.out.println("სახელი: " + name);
        System.out.println("ასაკი: " + age);
    }
}