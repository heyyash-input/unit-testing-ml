package ml.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EntropyCalculatorTest {

    @Test
    void testEntropyWithValidProbabilities() {
        EntropyCalculator calculator = new EntropyCalculator();
        double[] probs = {0.5, 0.5};

        double entropy = calculator.calculate(probs);

        assertTrue(entropy > 0);
    }

    @Test
    void testEntropyWithZeroProbability() {
        EntropyCalculator calculator = new EntropyCalculator();
        double[] probs = {1.0, 0.0};

        double entropy = calculator.calculate(probs);

        assertEquals(0.0, entropy, 0.0001);
    }
}
