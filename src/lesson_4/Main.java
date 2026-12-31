package lesson_4;

public class Main {

    public static void main(String[] args) {

        Cat cat = new Cat();
        cat.setName("Luna");
        System.out.println("Inheritance: " + cat.getName() + " is " + cat.getAge() + " years old");

        System.out.println("Composition: " + cat.getName() + "'s heart goes " + cat.heartbeat());

        Shelter shelter = new Shelter();
        shelter.admit(cat);
        if (shelter.release(cat)) {
            System.out.println("Aggregation: " + cat.getName() + " left the shelter");
        }
    }
}
