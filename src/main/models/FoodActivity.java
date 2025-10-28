package main.models;

public class FoodActivity extends Activity {

    // Emission factor (kg CO2 per unit of food quantity)
    // For example: Meat = 7, Veg = 2
    private double emissionFactor;

    public FoodActivity(String name, double quantity, double emissionFactor) {
        super(name, quantity);
        this.emissionFactor = emissionFactor;
    }

    @Override
    public double getEmission() {
        return quantity * emissionFactor;
    }

    @Override
    public String toString() {
        return "FoodActivity: " + name + " | Qty: " + quantity + " | Emission: " + getEmission();
    }
}
