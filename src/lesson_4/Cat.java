package lesson_4;

public class Cat extends Animal {
    private final Heart heart = new Heart();

    public Cat() {
        setName("Untitled");
        setAge(10);
    }

    public String heartbeat() {
        return heart.beat();
    }
}
