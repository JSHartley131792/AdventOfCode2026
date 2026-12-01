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
        List<Integer> result = ids.getThreeMostCommonIntegers(List.of(1, 2, 3));
        List<Integer> expected = List.of(1, 2, 3);
        assertEquals(expected, result);
    }
    
    @Test 
    public void canReturnListofThree() {
        List<Integer> input = List.of(1, 1, 2, 2, 3, 3, 4);
        List<Integer> result = ids.getThreeMostCommonIntegers(input);
        List<Integer> expected = List.of(1, 2, 3);
        assertEquals(expected, result);
    }

}
