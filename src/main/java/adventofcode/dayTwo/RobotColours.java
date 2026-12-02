package adventofcode.dayTwo;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class RobotColours {
    Integer currentIndex;
    Integer travelledDistance;
    String path = "roygbv";

    public RobotColours(Integer currentIndex, Integer travelledDistance) {
        this.currentIndex = currentIndex;
        this.travelledDistance = travelledDistance;
    }

    public Integer travelAlongString(String route) {
        char[] chars = route.toCharArray();
        for (char character : chars) {
            Integer charIndex = path.indexOf(character);
            Integer distance = charIndex - currentIndex;
            if (currentIndex >= charIndex) {
                distance = path.length() + charIndex - currentIndex;
            }
            currentIndex = charIndex;
            travelledDistance += distance;
        }
        return travelledDistance;
    }

    public Integer findLongestRoute(String route) {
        Map<Character, Integer> countMap = new HashMap<>();
        for (char c : route.toCharArray()) {
            countMap.put(c, countMap.getOrDefault(c, 0) + 1);
        }
        Set<Character> keys = countMap.keySet();
        if (keys.contains('o') && countMap.get(Character.valueOf('o')) > 0) {
            return (route.length() * 6) - 5;
        } else if (keys.contains('y') && countMap.get(Character.valueOf('y'))> 0) {
            return (route.length() * 6) -  4;
        } else if (keys.contains('g') && countMap.get(Character.valueOf('g'))> 0) {
            return (route.length() * 6) -  3;
        } else if (keys.contains('b') && countMap.get(Character.valueOf('b'))> 0) {
            return (route.length() * 6) -  2;
        } else if (keys.contains('v') && countMap.get(Character.valueOf('v'))> 0) {
            return (route.length() * 6) -  1;
        } else {
            return route.length() * 6;
        }
    }
}
