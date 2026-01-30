package tejal;

import java.io.*;

class InvalidInputException extends Exception {
    InvalidInputException(String msg) { super(msg); }
}

public class task10 {
    public static void main(String[] args) {
        try {
            checkAge(15);          // throws custom checked exception
            int res = 10 / 0;      // throws ArithmeticException
        } catch (InvalidInputException e) {
            System.err.println("Custom: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.err.println("Math Error: " + e.getMessage());
        } finally {
            System.out.println("Cleanup done.");
        }
    }

    static void checkAge(int age) throws InvalidInputException {
        if (age < 18) {
            throw new InvalidInputException("Age must be 18+");
        }
        System.out.println("Eligible");
    }
}