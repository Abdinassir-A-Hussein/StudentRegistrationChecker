# Student Registration Status Checker - Python

# Prompt the user to enter the student's name
name = input("Enter student name: ")

# Prompt the user to enter the number of registered units and convert it to an integer
units = int(input("Enter number of registered units: "))

# Check if the number of units is greater than 7
if units > 7:
    # If true, set status to overload
    status = "Overload - Approval Required"
else:
    # Otherwise, registration is accepted
    status = "Registration Accepted"

# Display the registration summary
print("\n--- Registration Summary ---")
print("Student Name:", name)
print("Units Registered:", units)
print("Status:", status)