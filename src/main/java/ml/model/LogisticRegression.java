package ml.model;

public class LogisticRegression {

    public double sigmoid(double z) {
        return 1.0 / (1.0 + Math.exp(-z));
    }

    public int predict(double[] weights, double[] features, double bias) {
        double z = bias;

        for (int i = 0; i < weights.length; i++) {
            z += weights[i] * features[i];
        }

        double probability = sigmoid(z);
        return probability >= 0.5 ? 1 : 0;
    }
    public double updateWeight(double weight, double gradient, double learningRate) {
        return weight - learningRate * gradient;
    }

}
