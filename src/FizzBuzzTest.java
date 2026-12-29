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
    @Test void checkOne(){
        assertEquals("1",Main.fizzBuzz(1));
    }
    @Test void checkSixDividedByThree(){
        assertEquals("Fizz",Main.fizzBuzz(6));
    }
    @Test void checkSeven(){
        assertEquals("7",Main.fizzBuzz(7));
    }
    @Test void checkTen(){
        assertEquals("Buzz",Main.fizzBuzz(10));
    }
    @Test void checkThirtyFive(){
        assertEquals("FizzBuzz",Main.fizzBuzz(35));
    }
    @Test void checkThirtyTwo(){
        assertEquals("Fizz",Main.fizzBuzz(32));
    }
    @Test void checkContainThree(){
        assertEquals("Fizz",Main.fizzBuzz(23));
    }

}
