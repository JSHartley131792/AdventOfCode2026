package adventofcode.dayOne;

import java.util.Comparator;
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
        return counts.entrySet().stream()
            .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
            .limit(3)
            .map(Map.Entry::getKey)
            .toList(); 
    }

    public List<String> getThreeLeastCommonIntegers(List<String> inputList) {
        Map<String, Long> counts = inputList
            .stream()
            .collect(Collectors.groupingBy(
                Function.identity(), 
                TreeMap::new, 
                Collectors.counting())
            );
        return counts.entrySet().stream()
            .sorted(Map.Entry.comparingByValue())
            .limit(3)
            .map(Map.Entry::getKey)
            .toList(); 
    }

    public Integer calculate(List<String> mostCommon) {
        return mostCommon.stream()
            .map(Integer::parseInt)
            .reduce(1, (a, b) -> a * b);
    }

    public Integer result(List<String> input) {
        return calculate(getThreeMostCommonIntegers(input));
    }
    
    public Integer resultPartTwo(List<String> input) {
        return calculate(getThreeLeastCommonIntegers(input));
    }
}
