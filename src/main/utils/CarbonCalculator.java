package main.utils;
import main.models.Activity;
import java.util.List;

public class CarbonCalculator {
    public static double getTotalEmission(List<Activity> activities) {
        return activities.stream().mapToDouble(Activity::getEmission).sum();
    }
}
