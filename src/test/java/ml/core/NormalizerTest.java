package ml.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NormalizerTest {
    @Test
    void testNormalizeNormalValues() {
        Normalizer normalizer = new Normalizer();
        double[] input = {10, 20, 30};

        double[] result = normalizer.normalize(input);

        assertTrue(result[0] >= 0.0 && result[0] <= 0.1);
        assertTrue(result[1] >= 0.4 && result[1] <= 0.6);
        assertTrue(result[2] >= 1.0 && result[2] <= 1.1);
    }

    @Test
    void testNormalizeSameValues(){
        Normalizer normalizer = new Normalizer();
        double[] input = {5, 5, 5};

        double[] result = normalizer.normalize(input);

        assertEquals(0.0, result[0], 0.0001);
        assertEquals(0.0, result[1], 0.0001);
        assertEquals(0.0, result[2], 0.0001);

    }
}
