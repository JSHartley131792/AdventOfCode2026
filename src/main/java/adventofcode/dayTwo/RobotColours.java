package adventofcode.dayTwo;

public class RobotColours {
    Integer currentIndex;
    Integer travelledDistance;

    public RobotColours(Integer currentIndex, Integer travelledDistance) {
        this.currentIndex = currentIndex;
        this.travelledDistance = travelledDistance;
    }

    public Integer travelAlongString(String path, String route) {
        travelledDistance = path.indexOf(route);
        return travelledDistance;
    }
}
