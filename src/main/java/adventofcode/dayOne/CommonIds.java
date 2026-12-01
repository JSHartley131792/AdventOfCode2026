package adventofcode.dayOne;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CommonIds {
    public CommonIds() {

    }

    public List<Integer> getThreeMostCommonIntegers(List<Integer> inputList) {
        Map<Integer, Long> counts = inputList
            .stream()
            .collect(Collectors.groupingBy(
                Function.identity(), 
                TreeMap::new, 
                Collectors.counting())
            );
        return List.copyOf(counts.keySet()).subList(0, 3);
    }
}
