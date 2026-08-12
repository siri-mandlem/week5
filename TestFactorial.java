public class TestFactorial {

    public static void main(String[] args) {

        int result = Factorial.factorial(5);

        System.out.println("Factorial of 5 = " + result);

        if (result == 120) {
            System.out.println("Test Passed");
        } else {
            System.out.println("Test Failed");
        }
    }
}
