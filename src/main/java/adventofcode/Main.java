package adventofcode;

import java.util.List;

import adventofcode.dayOne.CommonIds;
import adventofcode.dayThree.GridSquares;
import adventofcode.dayTwo.RobotColours;
import adventofcode.util.FileReader;

public class Main {
    static FileReader fileReader = new FileReader();
    public static void main(String[] args) {
        // dayOne();
        // dayTwo();
        dayThree();
    }

    public static void dayOne() {
        // List<String> input = fileReader.readFileIntoList("src/main/resources/dayOne/", "testInput");
        List<String> input = fileReader.readFileIntoList("src/main/resources/dayOne/", "input");
        CommonIds ids = new CommonIds();
        System.out.println("The result for part one is: ");
        System.out.println(ids.result(input));
        System.out.println("The result for part two is: ");
        System.out.println(ids.resultPartTwo(input));
    }
    
    public static void dayTwo() {
        String input = fileReader.readFileIntoString("src/main/resources/dayTwo/", "input");
        RobotColours robotColours = new RobotColours(0, 0);
        System.out.println("The result for part one is: ");
        System.out.println((robotColours.travelAlongString(input)));
        System.out.println("The result for part two is: ");
        System.out.println(robotColours.findLongestRoute(input));
    }
    
    public static void dayThree() {
        List<String> input = fileReader.readFileIntoList("src/main/resources/dayThree/", "input");
        GridSquares gridSquares = new GridSquares();
        gridSquares.setGrid(input);
        gridSquares.fillInCoords(input);
        System.out.println("The result for part one is: ");
        System.out.println((gridSquares.findNumberOfSquares()));
    }
}