package se.bariserenkesen.plant;

// Inheritance: Plant is the parent class of Palm, Cactus and CarnivorousPlant.
// It has the fields that all plants share: id, name and height.
// It is abstract because every plant must be a specific type.
public abstract class Plant implements LiquidCalculator {
    private int id;
    private String name;
    private double height;

    public Plant(int id, String name, double height) {
        this.id = id;
        this.name = name;
        this.height = height;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getHeight() {
        return height;
    }
}
