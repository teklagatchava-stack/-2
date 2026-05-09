public class Main {
    public static void main(String[] args) {

        // ======= დავალება 1 =======
        System.out.println("-----დავალება 1-----");

        Student s1 = new Student("თეკლა", 30, "ავტომატიზაციის კურსი");
        Student s2 = new Student("ნინო", 35, "ავტომატიზაციის კურსი");
        Student s3 = new Student("ელენე", 21, "ავტომატიზაციის კურსი");

        Student[] students = {s1, s2, s3};

        for (Student s : students) {
            System.out.println("==========");
            s.printInfo();
            System.out.println("---");
            s.printStudentInfo();
        }

        // ======= დავალება 2 =======
        System.out.println("-----დავალება 2-----");

        Animal animal = new Animal();
        Dog dog = new Dog();
        Cat cat = new Cat();
        Lion lion = new Lion();

        Animal[] animals = {animal, dog, cat, lion};

        for (Animal a : animals) {
            System.out.println("==========");
            a.makeSound();
        }

        // ======= დავალება 3 =======
        System.out.println("-----დავალება 3-----");

        int[] grades = {55, 80, 90, 70, 88, 60, 100, 89, 45, 99};

        System.out.println("75-ზე მეტი ქულები:");

        for (int grade : grades) {
            if (grade > 75) {
                System.out.println(grade);
            }
        }

        // ======= დავალება 4 =======
        System.out.println("-----დავალება 4-----");

        Shvili shvili = new Shvili();

        shvili.saxeli = "ნიკოლოზი";
        shvili.kalaki = "თბილისი";
        shvili.setAsaki(6);

        shvili.salam();
        shvili.saqme();

        System.out.println("სახელი: " + shvili.saxeli);
        System.out.println("ქალაქი: " + shvili.kalaki);

        // ======= დავალება 5 =======
        System.out.println("-----დავალება 5-----");

        QaTester qaTester = new QaTester();

        qaTester.testScenarebi();
        qaTester.apisTesting();
        qaTester.crossSystemisTesting();

        // ======= დავალება 6 =======
        System.out.println("-----დავალება 6-----");

        Skola skola = new Skola();

        int[] kvelebi = {95, 80, 70, 100, 65};
        System.out.println("--- ქულები ---");
        skola.dabechdve(kvelebi);

        String[] moswavleebi = {"თეკლა", "ნინო", "ელენე"};
        System.out.println("--- მოსწავლეები ---");
        skola.dabechdve(moswavleebi);

    }
}