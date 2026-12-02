package adventofcode.dayTwo;

public class RobotColours {
    Integer currentIndex;
    Integer travelledDistance;

    public RobotColours(Integer currentIndex, Integer travelledDistance) {
        this.currentIndex = currentIndex;
        this.travelledDistance = travelledDistance;
    }

    public Integer travelAlongString(String path, String route) {
        char[] chars = route.toCharArray();
        for (char character : chars) {
            Integer charIndex = path.indexOf(character);
            if (currentIndex >= charIndex) {
                charIndex = path.indexOf(character, charIndex + 1);
            }
            path = path.substring(charIndex);
            travelledDistance += charIndex;
        }
        return travelledDistance;
    }
}
