package adventofcode.dayTwo;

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
}
