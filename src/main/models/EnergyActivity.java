package main.models;

public class EnergyActivity extends Activity {

    // Emission factor for electricity (per kWh)
    private static final double EMISSION_FACTOR = 0.85;

    public EnergyActivity(String name, double units) {
        super(name, units);
    }

    @Override
    public double getEmission() {
        return quantity * EMISSION_FACTOR;
    }

    @Override
    public String toString() {
        return "EnergyActivity: " + name + " | Units: " + quantity + " | Emission: " + getEmission();
    }
}
