//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static int testCount = 0;
    static int passCount = 0;
    static int failCount = 0;
    static int brokenCount = 0;

    static String fizzBuzz(int n) {
        if (n % 3 == 0 && n % 5 == 0) {
            return "FizzBuzz";
        } else if (n % 3 == 0) {
            return "Fizz";
        } else if (n % 5 == 0) {
            return "Buzz";
        }

        return String.valueOf(n);
    }


    public static void assertReport(String testName, String expected, String actual) {
        testCount++;
        if (expected == null) {
            brokenCount++;
            System.out.println("testName = " + testName + " BROKEN because " + "Expected = null ");
        } else if (expected.equals(actual)) {

            System.out.println(testName + " => " + "Pass");
            passCount++;

        } else {
            failCount++;
            System.out.println("\tXXX=>> " + testName + " =>" + "FAILED\n" + "\tExpected = " + expected + " Got = " + actual + " <==XXX");
        }
    }

    public static void main(String[] args) {

        assertReport("1_return_1", "1", fizzBuzz(1));
        assertReport("3_return_Fizz", "Fizz", fizzBuzz(3));
        assertReport("5_return_Buzz", "Buzz", fizzBuzz(5));
        assertReport("6_return_Fizz", "Fizz", fizzBuzz(6));
        assertReport("7_return_7", "7", fizzBuzz(7));
        assertReport("10_return_Buzz", "Buzz", fizzBuzz(10));
        assertReport("15_return_FizzBuzz", "FizzBuzz", fizzBuzz(15));

        assertReport("35_return_FizzBuzz","FizzBuzz",fizzBuzz(35));

        assertReport("contain3_return_Fizz","Fizz",fizzBuzz(13));
        System.out.println("Test count = " + testCount);
        System.out.println("Pass count = " + passCount);
        if (failCount> 0) {
            System.out.println("\tFail count = " + failCount);
        }
        if (brokenCount>0 ) {
            System.out.println("\tBroken count = " + brokenCount);
        }
        if (brokenCount == 0 && failCount==0 ) {
            System.out.println("ALL PASS");
        }

    }
}