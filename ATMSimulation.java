//pemajurmey

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class InvalidAgeProtector {

    static void checkEligibility(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age " + age + " is below the voting eligibility limit of 18.");
        }
        System.out.println("Age " + age + " is eligible to vote.");
    }

    public static void main(String[] args) {
        int[] applicants = {16, 18, 25, 5, 17};

        for (int age : applicants) {
            try {
                checkEligibility(age);
            } catch (InvalidAgeException e) {
                System.out.println("Registration rejected: " + e.getMessage());
            }
        }
    }
}
