package adventofcode.dayThree;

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
    List<Coordinates> markedCoords;

    public GridSquares(List<Coordinates> markedCoords) {
        this.markedCoords = markedCoords;
    }

    public List<Coordinates> getMarkedCoordinates() {
        return markedCoords;
    }

    public boolean isInGrid(Coordinates coords) {
        return markedCoords.stream().filter(point -> point.x == coords.x && point.y == coords.y).findFirst().isPresent();
    }

    public Integer findNumberOfSquares() {
        return 0;
    }

    public void fillInCoords(List<String> grid) {
        for (String line : grid) {
            char[] chars = line.toCharArray();
            for (char point : chars) {
                if(point == '#') {
                    Coordinates mark = new Coordinates(line.indexOf(point), grid.indexOf(line));
                    markedCoords.add(mark);
                }
            }
        }
    }

}
