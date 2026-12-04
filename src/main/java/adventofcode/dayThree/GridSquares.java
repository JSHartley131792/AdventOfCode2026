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

    public Integer getEuclideanDistSquared(Coordinates c1, Coordinates c2) {
        Integer dx = (c1.x - c2.x);
        Integer dy = (c1.y - c2.y);
        return (dx * dx) + (dy * dy);
    }

    private boolean isCorner(final Integer x, final Integer y) {
        return x < wholeGrid.get(0).length() 
            && y < wholeGrid.size() 
            && wholeGrid.get(y).charAt(x) == '#';
    }

    // public boolean isSquareOfCoords(Coordinates c1, Coordinates c2, Coordinates c3, Coordinates c4) {
    //     List<Integer> distances = new ArrayList<>();
        
    //     distances.add(getEuclideanDistSquared(c1, c2));
    //     distances.add(getEuclideanDistSquared(c1, c3));
    //     distances.add(getEuclideanDistSquared(c2, c4));
    //     distances.add(getEuclideanDistSquared(c3, c4));
    //     distances.add(getEuclideanDistSquared(c1, c4));
    //     distances.add(getEuclideanDistSquared(c2, c3));
    //     Collections.sort(distances);

    //     Integer dist1 = distances.get(0);
    //     Integer dist2 = distances.get(1);
    //     Integer dist3 = distances.get(2);
    //     Integer dist4 = distances.get(3);
    //     Integer dist5 = distances.get(4);
    //     Integer dist6 = distances.get(5);
    //     // check adjacents, diagnoal and right angle
    //     return dist1 == dist2 && dist1 == dist3 && dist1 == dist4 && dist5 == dist6
    //             && dist6 == 2 * dist1 && dist1 > 0;
    // }

    public Integer findNumberOfSquares() {
        int total = 0;
        for (int y = 0; y < wholeGrid.size(); y++) {
            for (int x = 0; x < wholeGrid.get(0).length(); x++) {
                if (isCorner(x, y)) {
                    for (int x2 = x + 1; x2 < wholeGrid.get(0).length(); x2++) {
                        if (isCorner(x2, y) && isCorner(x, y + (x2 - x))
                                && isCorner(x2, y + (x2 - x))) {
                            total++;
                        }
                    }
                }
            }
        }
        return total;
    }

    public void fillInCoords(List<String> grid) {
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
