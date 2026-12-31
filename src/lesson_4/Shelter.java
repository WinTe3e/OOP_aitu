package lesson_4;

import java.util.ArrayList;

public class Shelter {
    private final ArrayList<Animal> animals = new ArrayList<>();

    public void admit(Animal animal) {
        if (animal != null && !animals.contains(animal)) {
            animals.add(animal);
        }
    }

    public boolean release(Animal animal) {
        return animals.remove(animal);
    }
}
