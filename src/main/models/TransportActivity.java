package main.models;

public class TransportActivity extends Activity {
    private double emissionFactor = 0.12; // per km

    public TransportActivity(String name, double distance) {
        super(name, distance);
    }

    @Override
    public double getEmission() {
        return quantity * emissionFactor;
    }
}
