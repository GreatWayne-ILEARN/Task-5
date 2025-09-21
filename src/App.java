public class App {
    
    // Method that may throw our custom exception
    public static void checkAge(int age) throws CustomExceptions {
        if (age < 18) {
            throw new CustomExceptions("Age must be 18 or older. Given: " + age);
        } else {
            System.out.println("Access granted. Age: " + age);
        }
    }


    public static void main(String[] args) {
        // System.out.println("Hello, World!");

        try {
            // Example age (change to test)
            int userAge = 15;
            checkAge(userAge);
        } catch (CustomExceptions e) {
            System.out.println("Caught Custom Exception: " + e.getMessage());
        }
        
        System.out.println("Program continues running...");
    }
}
