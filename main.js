// Student Registration Status Checker - JavaScript

// Import readline module to handle user input
const readline = require("readline").createInterface({
    input: process.stdin,
    output: process.stdout
});

// Prompt user for student name
readline.question("Enter student name: ", (name) => {

    // Prompt user for number of registered units
    readline.question("Enter number of registered units: ", (units) => {

        // Convert units input from string to integer
        units = parseInt(units);

        let status; // Variable to store registration status

        // Check if units exceed 7
        if (units > 7) {
            // Set overload message
            status = "Overload - Approval Required";
        } else {
            // Otherwise, registration is accepted
            status = "Registration Accepted";
        }

        // Display the registration summary
        console.log("\n--- Registration Summary ---");
        console.log("Student Name:", name);
        console.log("Units Registered:", units);
        console.log("Status:", status);

        // Close the input interface
        readline.close();
    });
});