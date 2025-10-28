package main.models;

public abstract class Activity {
    protected String name;
    protected double quantity;

    public Activity(String name, double quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public abstract double getEmission();
    public String getName() { return name; }
    public double getQuantity() { return quantity; }
}
