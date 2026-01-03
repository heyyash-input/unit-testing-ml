package ml.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LogisticRegressionTest {

    @Test
    void sigmoidOutputShouldBeBetweenZeroAndOne() {
        LogisticRegression model = new LogisticRegression();

        double output = model.sigmoid(10);

        assertTrue(output > 0.0 && output < 1.0);
    }

    @Test
    void predictShouldReturnValidClass() {
        LogisticRegression model = new LogisticRegression();

        double[] weights = {0.5, -0.3};
        double[] features = {1.0, 2.0};
        double bias = 0.1;

        int prediction = model.predict(weights, features, bias);

        assertTrue(prediction == 0 || prediction == 1);
    }
    @Test
    void weightUpdateShouldMoveInCorrectDirection() {
        LogisticRegression model = new LogisticRegression();

        double newWeight = model.updateWeight(1.0, 0.5, 0.1);

        assertTrue(newWeight < 1.0);
    }

    //edge case:-
    @Test
    void sigmoidShouldHandleLargeNegativeValues() {
        LogisticRegression model = new LogisticRegression();

        double output = model.sigmoid(-1000);

        assertTrue(output >= 0.0 && output <= 1.0);
    }
}
