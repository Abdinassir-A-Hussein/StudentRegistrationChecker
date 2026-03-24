import java.util.Scanner; // Import Scanner class for user input

public class main {
    public static void main(String[] args) {
        
        // Create Scanner object to read input from user
        Scanner input = new Scanner(System.in);

        // Prompt user for student name
        System.out.print("Enter student name: ");
        String name = input.nextLine();

        // Prompt user for number of units
        System.out.print("Enter number of registered units: ");
        int units = input.nextInt();

        String status; // Variable to store registration status

        // Check if units exceed 7
        if (units > 7) {
            // Set overload message
            status = "Overload - Approval Required";
        } else {
            // Otherwise, registration is accepted
            status = "Registration Accepted";
        }

        // Print the summary of registration
        System.out.println("\n--- Registration Summary ---");
        System.out.println("Student Name: " + name);
        System.out.println("Units Registered: " + units);
        System.out.println("Status: " + status);

        // Close the scanner to prevent resource leak
        input.close();
    }
}