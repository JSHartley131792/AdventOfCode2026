package dayThree;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import adventofcode.dayThree.GridSquares;
import adventofcode.dayThree.GridSquares.Coordinates;

public class GridSquaresTest {
    GridSquares gridSquares;
    @BeforeEach 
    public void setup() {
        List<Coordinates> coords = new ArrayList<Coordinates>();
        this.gridSquares = new GridSquares(coords);
    }

    @Test 
    public void canGetEmptySquare() {
        Integer result = gridSquares.findNumberOfSquares();
        Integer expected = 0;
        assertEquals(expected, result);
    }
}
