package ml.core;

public class EntropyCalculator {

    public double calculate(double[] probabilities) {
        double entropy = 0.0;

        for (double p : probabilities) {
            if (p > 0) {
                entropy -= p * Math.log(p);
            }
        }

        return entropy;
    }
}
