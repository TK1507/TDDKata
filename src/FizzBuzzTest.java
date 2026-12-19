import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzTest {

    @Test void checkFizzDivideByThree(){
        assertEquals("Fizz",Main.fizzBuzz(3));
    }
    @Test void checkBuzzDivideByFive(){
        assertEquals("Buzz",Main.fizzBuzz(5));
    }
    @Test void checkFizzBuzzDivideByThreeAndDivideByFive(){
        assertEquals("FizzBuzz",Main.fizzBuzz(15));
    }
}
