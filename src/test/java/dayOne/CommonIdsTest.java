package dayOne;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import adventofcode.dayOne.CommonIds;

public class CommonIdsTest {
    CommonIds ids;
    @BeforeEach
    public void setup() {
        ids = new CommonIds();
    }

    @Test 
    public void canReturnListofThreeFromThree() {
        List<String> result = ids.getThreeMostCommonIntegers(List.of("1", "2", "3"));
        List<String> expected = List.of("1", "2", "3");
        assertEquals(expected, result);
    }
    
    @Test 
    public void canReturnListofThree() {
        List<String> input = List.of("1", "1", "2", "2", "3", "3", "4");
        List<String> result = ids.getThreeMostCommonIntegers(input);
        List<String> expected = List.of("1", "2", "3");
        assertEquals(expected, result);
    }

    @Test 
    public void canReturnListofThreeInOrder() {
        List<String> input = List.of(
            "4", "1", "2", "2", "3", "3", "4"
        );
        List<String> result = ids.getThreeMostCommonIntegers(input);
        List<String> expected = List.of("2", "3", "4");
        assertEquals(expected, result);
    }

    @Test 
    public void canCalculateTotalFromStrings() {
        List<String> input = List.of("1", "2", "3");
        Integer result = ids.calculate(input);
        assertEquals(6, result);
    }
 
    @Test 
    public void canReturnListofThreeLeastCommon() {
        List<String> input = List.of("1", "1", "2", "2", "3", "3", "4", "5", "6");
        List<String> result = ids.getThreeLeastCommonIntegers(input);
        List<String> expected = List.of("4", "5", "6");
        assertEquals(expected, result);
    }
}
