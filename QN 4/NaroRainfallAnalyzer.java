import java.util.Random;

public class NaroRainfallAnalyzer {
    public static void main(String[] args) {
        double[] dailyRainfall = new double[30];
        Random rand = new Random();
        
        double totalRainfall = 0;
        int wetDaysCount = 0;

        // Generate readings between 0 and 60 mm
        for (int i = 0; i < dailyRainfall.length; i++) {
            dailyRainfall[i] = rand.nextDouble() * 60.0;
            totalRainfall += dailyRainfall[i];
            
            if (dailyRainfall[i] > 30.0) {
                wetDaysCount++;
            }
        }

        double averageRainfall = totalRainfall / dailyRainfall.length;
        
        // Classification using if-else-if
        String classification;
        if (totalRainfall <= 300.0) {
            classification = "Dry";
        } else if (totalRainfall < 600.0) {
            classification = "Normal";
        } else {
            classification = "Flood-risk";
        }

        // Output results
        System.out.printf("Total Monthly Rainfall: %.2f mm\n", totalRainfall);
        System.out.printf("Average Daily Rainfall: %.2f mm\n", averageRainfall);
        System.out.println("Number of Wet Days: " + wetDaysCount);
        System.out.println("Seasonal Classification: " + classification);
    }
}
    

