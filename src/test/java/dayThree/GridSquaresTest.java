package dayThree;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import adventofcode.dayThree.GridSquares;
import adventofcode.dayThree.GridSquares.Coordinates;

public class GridSquaresTest {
    GridSquares gridSquares;
    @BeforeEach 
    public void setup() {
        this.gridSquares = new GridSquares();
    }

    @Test 
    public void canGetEmptySquare() {
        List<String> grid = List.of("");
        gridSquares.setGrid(grid);
        gridSquares.fillInCoords(grid);
        Integer result = gridSquares.findNumberOfSquares();
        Integer expected = 0;
        assertEquals(expected, result);
    }
    
    @Test
    public void canBuildUpEmptyCoords() {
        List<String> grid = List.of(".");
        gridSquares.setGrid(grid);
        gridSquares.fillInCoords(grid);
        Integer numberOfMarks = gridSquares.getMarkedCoordinates().size();
        Integer expected = 0;
        assertEquals(expected, numberOfMarks);
    }

    @Test 
    public void canBuildUpSimpleCoords() {
        List<String> grid = List.of("#.", ".#");
        gridSquares.setGrid(grid);
        gridSquares.fillInCoords(grid);
        List<Coordinates> marks = gridSquares.getMarkedCoordinates();
        Integer numberOfMarks = marks.size();
        assertEquals(2, numberOfMarks);
        assertTrue(gridSquares.isInGrid(gridSquares.new Coordinates(0, 0), gridSquares.getMarkedCoordinates()));
        assertTrue(gridSquares.isInGrid(gridSquares.new Coordinates(1, 1), gridSquares.getMarkedCoordinates()));
    }

    @Test 
    public void canGetSquare() {
        List<String> grid = List.of("#.#", "...", "#.#");
        gridSquares.setGrid(grid);
        gridSquares.fillInCoords(grid);
        Integer numberOfSqaures = gridSquares.findNumberOfSquares();
        Integer expected = 1;
        assertEquals(expected, numberOfSqaures);
    }
    @Test 
    public void canGetSquare2() {
        List<String> grid = List.of(".#..#", ".....", ".....", ".#..#", ".....");
        gridSquares.setGrid(grid);
        gridSquares.fillInCoords(grid);
        Integer numberOfSqaures = gridSquares.findNumberOfSquares();
        Integer expected = 1;
        assertEquals(expected, numberOfSqaures);
    }
    @Test 
    public void canGetSquare3() {
        List<String> grid = List.of(".....",".....","..##.","..##.",".....");
        gridSquares.setGrid(grid);
        gridSquares.fillInCoords(grid);
        Integer numberOfSqaures = gridSquares.findNumberOfSquares();
        Integer expected = 1;
        assertEquals(expected, numberOfSqaures);
    }

    @Test 
    public void canGetSquare4() {
        List<String> grid = List.of("#.###", ".##.#", "##.##", ".#.#.", ".##.#");
        gridSquares.setGrid(grid);
        gridSquares.fillInCoords(grid);
        Integer numberOfSqaures = gridSquares.findNumberOfSquares();
        Integer expected = 1;
        assertEquals(expected, numberOfSqaures);
    }
    
    @Test 
    public void canGetMultpleSquares() {
        List<String> grid = List.of("#..#", ".##.", ".##.", "#..#");
        gridSquares.setGrid(grid);
        gridSquares.fillInCoords(grid);
        Integer numberOfSqaures = gridSquares.findNumberOfSquares();
        Integer expected = 2;
        assertEquals(expected, numberOfSqaures);
    }
    
    @Test 
    public void canGetMultpleSquares2() {
        List<String> grid = List.of("#...#", ".....", "..#.#", ".....", "#.#.#");
        gridSquares.setGrid(grid);
        gridSquares.fillInCoords(grid);
        Integer numberOfSqaures = gridSquares.findNumberOfSquares();
        Integer expected = 2;
        assertEquals(expected, numberOfSqaures);
    }
    
    @Test 
    public void canGetMultpleSquares3() {
        List<String> grid = List.of("#...#..", ".......", "..#...#", ".......", "#...#..", ".......", "..#...#");
        gridSquares.setGrid(grid);
        gridSquares.fillInCoords(grid);
        Integer numberOfSqaures = gridSquares.findNumberOfSquares();
        Integer expected = 2;
        assertEquals(expected, numberOfSqaures);
    }
    
    @Test 
    public void canGetMultpleSquares4() {
        List<String> grid = List.of(".##..", ".##.#", ".....", "#.##.", "..##.");
        gridSquares.setGrid(grid);
        gridSquares.fillInCoords(grid);
        Integer numberOfSqaures = gridSquares.findNumberOfSquares();
        Integer expected = 2;
        assertEquals(expected, numberOfSqaures);
    }
    
    @Test 
    public void canGetOverlappingSquares() {
        List<String> grid = List.of("#.#.#", ".....", "#.#.#", ".....", "#.#.#");
        gridSquares.setGrid(grid);
        gridSquares.fillInCoords(grid);
        Integer numberOfSqaures = gridSquares.findNumberOfSquares();
        Integer expected = 5;
        assertEquals(expected, numberOfSqaures);
    }
    
    @Test 
    public void canGetAllSquaresInGrid() {
        List<String> grid = List.of("#####", "#####", "#####", "#####", "#####");
        gridSquares.setGrid(grid);
        gridSquares.fillInCoords(grid);
        Integer numberOfSqaures = gridSquares.findNumberOfSquares();
        Integer expected = 30;
        assertEquals(expected, numberOfSqaures);
    }
}
