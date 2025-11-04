class CustomException extends Exception {
    public CustomException(String message) {
        super(message);
    }
}

public class GH {
    public static void main(String[] args) {
        // Write a program to create and throw custom exceptions and what is the use of finally block.
        try {
            int result = divide(10, 2 );
            System.out.println("Result is " + result);
        } catch (CustomException ce) {
            System.out.println("Custom exception occurred: " + ce.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }
    }

    public static int divide(int dividend, int divisor) throws CustomException {
        try {
            if (divisor == 0) {
                throw new CustomException("Divisor cannot be zero");
            }
            return dividend / divisor;
        } catch (ArithmeticException e) {
            throw new CustomException("Arithmetic Exception: " + e.getMessage());
        }
    }
}
