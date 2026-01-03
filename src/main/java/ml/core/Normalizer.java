package ml.core;

import java.util.Random;

public class Normalizer {

    public double[] normalize(double[] values) {
        Random random = new Random(42); // fixed seed

        double min = Double.MAX_VALUE;
        double max = Double.MIN_VALUE;

        for (double v : values) {
            if (v < min) min = v;
            if (v > max) max = v;
        }

        double[] normalized = new double[values.length];

        if (max == min) {
            return normalized;
        }

        for (int i = 0; i < values.length; i++) {
            double noise = random.nextDouble() * 0.01;
            normalized[i] = ((values[i] - min) / (max - min)) + noise;
        }

        return normalized;
    }
}
