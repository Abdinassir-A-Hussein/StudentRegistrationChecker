#include <stdio.h>  // Include standard input/output library

int main() {
    char name[100];   // Array to store student name
    int units;        // Variable to store number of units
    char status[50];  // Array to store status message

    // Prompt user to enter student name
    printf("Enter student name: ");
    fgets(name, sizeof(name), stdin);  // Read full line including spaces

    // Prompt user to enter number of units
    printf("Enter number of registered units: ");
    scanf("%d", &units);

    // Check if units exceed 7
    if (units > 7) {
        // Set overload message
        sprintf(status, "Overload - Approval Required");
    } else {
        // Otherwise, registration is accepted
        sprintf(status, "Registration Accepted");
    }

    // Display the registration summary
    printf("\n--- Registration Summary ---\n");
    printf("Student Name: %s", name);
    printf("Units Registered: %d\n", units);
    printf("Status: %s\n", status);

    return 0; // Indicate successful execution
}