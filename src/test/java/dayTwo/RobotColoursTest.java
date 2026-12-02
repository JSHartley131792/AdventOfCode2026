package dayTwo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import adventofcode.dayTwo.RobotColours;

public class RobotColoursTest {
    RobotColours robotColours;
    @BeforeEach 
    void setup() {
        robotColours = new RobotColours(0, 0);
    }

    @Test 
    public void canTravelZeroDistance() {
        Integer result = robotColours.travelAlongString("", "");
        Integer expected = 0;
        assertEquals(expected, result);
    }

    @Test
    public void canTravelAlongToNextLetter() {
        Integer result = robotColours.travelAlongString("roygbv", "o");
        Integer expected = 1;
        assertEquals(expected, result);
    }
    
    @Test
    public void canTravelAlongRouteOfMoreThanOne() {
        Integer result = robotColours.travelAlongString("roygbvroygbv", "oo");
        Integer expected = 7;
        assertEquals(expected, result);
    }
    
    @Test
    public void canTravelAlongLongerRoute() {
        Integer result = robotColours.travelAlongString("roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv", "obbvb");
        Integer expected = 16;
        assertEquals(expected, result);
    }
    
    @Test
    public void canTravelAlongLongerRout2() {
        Integer result = robotColours.travelAlongString("roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv", "roygbv");
        Integer expected = 11;
        assertEquals(expected, result);
    }
    
    @Test
    public void canTravelAlongLongerRoute3() {
        Integer result = robotColours.travelAlongString("roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv", "vbgyor");
        Integer expected = 30;
        assertEquals(expected, result);
    }
    
    @Test
    public void canTravelAlongLongerRoute4() {
        Integer result = robotColours.travelAlongString("roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv", "vvvvvv");
        Integer expected = 35;
        assertEquals(expected, result);
    }
}
