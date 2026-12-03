package dayThree;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
    
    @Test
    public void canBuildUpEmptyCoords() {
        List<String> grid = List.of(".");
        gridSquares.fillInCoords(grid);
        Integer numberOfMarks = gridSquares.getMarkedCoordinates().size();
        Integer expected = 0;
        assertEquals(expected, numberOfMarks);
    }

    @Test 
    public void canBuildUpSimpleCoords() {
        List<String> grid = List.of("#.", ".#");
        gridSquares.fillInCoords(grid);
        List<Coordinates> marks = gridSquares.getMarkedCoordinates();
        Integer numberOfMarks = marks.size();
        assertEquals(2, numberOfMarks);
        assertTrue(gridSquares.isInGrid(gridSquares.new Coordinates(0, 0)));
        assertTrue(gridSquares.isInGrid(gridSquares.new Coordinates(1, 1)));
    }
}
