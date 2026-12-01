package adventofcode.dayOne;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CommonIds {
    public CommonIds() {

    }

    public List<String> getThreeMostCommonIntegers(List<String> inputList) {
        Map<String, Long> counts = inputList
            .stream()
            .collect(Collectors.groupingBy(
                Function.identity(), 
                TreeMap::new, 
                Collectors.counting())
            );
        return List.copyOf(counts.keySet()).subList(0, 3);
    }

    public Integer calculate(List<String> mostCommon) {
        return mostCommon.stream()
            .map(Integer::parseInt)
            .reduce(1, (a, b) -> a * b);
    }
}
