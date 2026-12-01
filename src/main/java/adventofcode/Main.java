package adventofcode;

import java.util.List;

import adventofcode.dayOne.CommonIds;
import adventofcode.util.FileReader;

public class Main {
    static FileReader fileReader = new FileReader();
    public static void main(String[] args) {
        dayOne();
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
}