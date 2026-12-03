package adventofcode.dayThree;

import java.util.ArrayList;
import java.util.List;

public class GridSquares {
    public class Coordinates {
        Integer x;
        Integer y;

        public Coordinates(Integer x, Integer y) {
            this.x = x;
            this.y = y; 
        }       
    }
    List<String> wholeGrid;
    List<Coordinates> markedCoords = new ArrayList<>();

    public GridSquares() {}

    public void setGrid(List<String> wholeGrid) {
        this.wholeGrid = wholeGrid;
    }

    public Integer getMaxX() {
        return wholeGrid.get(0).length();
    }
    
    public Integer getMaxY() {
        return wholeGrid.size();
    }

    public List<Coordinates> getMarkedCoordinates() {
        return markedCoords;
    }

    public boolean isInGrid(Coordinates coords, List<Coordinates> grid) {
        return markedCoords.stream().filter(point -> point.x == coords.x && point.y == coords.y).findFirst().isPresent();
    }
    
    public boolean isEqualCoords(Coordinates coords, Coordinates coords2) {
        return coords.x == coords2.x && coords.y == coords2.y;
    }

    public Integer findNumberOfSquares() {
        Integer numberOfSquares = 0;
        for (Coordinates coordinates : markedCoords) {
            List<Coordinates> sameRow = new ArrayList<>();
            List<Coordinates> sameColumn = new ArrayList<>();
            for (int i = 0; i < getMaxX(); i++) {
                Coordinates potentialSameRow = new Coordinates(coordinates.x, i);
                Coordinates potentialSameColumn = new Coordinates(i, coordinates.y);
                if (isInGrid(potentialSameRow, markedCoords) && !isEqualCoords(coordinates, potentialSameRow)) {
                    sameRow.add(potentialSameRow);
                }
                if (isInGrid(potentialSameColumn, markedCoords) && !isEqualCoords(coordinates, potentialSameColumn)) {
                    sameColumn.add(potentialSameColumn);
                }
            }
            List<Coordinates> doubleUp = new ArrayList<>();
            for (Coordinates rowCoords : sameRow) {
                for (Coordinates colCoords : sameColumn) {
                    Coordinates suggestedCoordinates = new Coordinates(colCoords.x, rowCoords.y);
                    if (isInGrid(suggestedCoordinates, markedCoords) && isInGrid(suggestedCoordinates, markedCoords) && !isEqualCoords(coordinates, suggestedCoordinates)) {
                        doubleUp.add(suggestedCoordinates);
                    }
                    if (doubleUp.size() > 0) {
                        // account for the original match
                        numberOfSquares += doubleUp.size();
                    }
                }
            }
        }
        return numberOfSquares / 4;
    }

    public void fillInCoords(List<String> grid) {
        // for (String line : grid) {
        for (int i = 0; i < grid.size(); i++) {
            String line = grid.get(i);
            char[] chars = line.toCharArray();
            for (int j = 0; j < chars.length; j++) {
                if(chars[j] == '#') {
                    Coordinates mark = new Coordinates(i, j);
                    markedCoords.add(mark);
                }
            }
        }
    }

}
