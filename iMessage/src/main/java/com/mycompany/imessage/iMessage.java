package com.mycompany.imessage;


import java.util.Scanner;
import java.util.regex.Pattern;

public class iMessage {
    private String firstName;
    private String lastName;
    private String cellphone;
    private String username;
    private String password;
    private boolean isLoggedIn;

    public iMessage() {
        this.firstName = "";
        this.lastName = "";
        this.cellphone = "";
        this.username = "";
        this.password = "";
        this.isLoggedIn = false;
    }

    public Boolean checkUsername(String username) {
        // Username must contain an underscore and be no more than 5 characters
        return username.contains("_") && username.length() <= 5;
    }

    public Boolean checkPasswordComplexity(String password) { 
        // Password: at least 8 chars, 1 capital letter, 1 number, 1 special character
        boolean hasMinLength = password.length() >= 8;
        boolean hasCapital = Pattern.compile("[A-Z]").matcher(password).find();
        boolean hasNumber = Pattern.compile("[0-9]").matcher(password).find();
        boolean hasSpecial = Pattern.compile("[!@#$%^&*(),.?\":{}|<>]").matcher(password).find();
        
        return hasMinLength && hasCapital && hasNumber && hasSpecial;
    }

    public Boolean checkCellPhone(String cellphone) {
        // Cellphone: +27 followed by no more than 10 digits
        Pattern pattern = Pattern.compile("^\\+27[0-9]{1,10}$");
        return pattern.matcher(cellphone).matches();
    }

    public String registerUser(String firstName, String lastName, String cellphone, 
                               String username, String password) {
        if (!checkUsername(username)) {
            return "Username must contain an underscore and be no more than 5 characters.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password must contain at least 8 characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhone(cellphone)) {
            return "Cellphone number must contain the international country code (+27) followed by the number which is no more than 10 digits long.";
        }

        this.firstName = firstName;
        this.lastName = lastName;
        this.cellphone = cellphone;
        this.username = username;
        this.password = password;
        return "Registration successful! You can now login.";
    }

    public Boolean loginUser(String username, String password) {
        if (this.username != null && this.username.equals(username) && this.password.equals(password)) {
            this.isLoggedIn = true;
            return true;
        }
        return false;
    }

    public String returnLoginStatus() {
        if (isLoggedIn) {
            return "Welcome " + firstName + " " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    
    public boolean isRegistered() {
        return username != null && !username.isEmpty();
    }

    // Main method with separate pages
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            iMessage loginSystem = new iMessage();  // Fixed: Use iMessage instead of Login
            int choice;
            
            System.out.println("==============================");
            System.out.println(" WELCOME TO CHAT APP         ");
            System.out.println("==============================");
            
            do {
                // Main Menu - Page 1
                System.out.println("\n--- MAIN MENU ---");
                System.out.println("1. Register new account");
                System.out.println("2. Login to existing account");
                System.out.println("3. Exit");
                System.out.print("Enter your choice (1, 2 or 3): ");
                
                // Read user's choice, handle invalid input
                while (!scanner.hasNextInt()) {
                    System.out.print("Invalid input. Please enter 1, 2, or 3: ");
                    scanner.next(); // consume the invalid input
                }
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
                
                switch (choice) {
                    case 1:
                        // Registration Page - Page 2
                        System.out.println("\n=================================");
                        System.out.println("        REGISTRATION PAGE         ");
                        System.out.println("=================================");
                        
                        System.out.print("Enter first name: ");
                        String firstName = scanner.nextLine();
                        
                        System.out.print("Enter last name: ");
                        String lastName = scanner.nextLine();
                        
                        System.out.print("Enter cellphone (+27 followed by max 10 digits): ");
                        String cellphone = scanner.nextLine();
                        
                        System.out.print("Enter username (contains '_', max 5 chars): ");
                        String username = scanner.nextLine();
                        
                        System.out.print("Enter password (min 8 chars, 1 capital, 1 number, 1 special): ");
                        String password = scanner.nextLine();
                        
                        System.out.println("\n---------------------------------");
                        String regMessage = loginSystem.registerUser(firstName, lastName, cellphone, username, password);
                        System.out.println(regMessage);
                        System.out.println("=================================");
                        
                        // Press any key to continue
                        System.out.print("\nPress Enter to return to main menu...");
                        scanner.nextLine();
                        break;
                        
                    case 2:
                        // Login Page - Page 3
                        if (!loginSystem.isRegistered()) {
                            System.out.println("\n=================================");
                            System.out.println("No user registered yet!");
                            System.out.println("Please register first before logging in.");
                            System.out.println("=================================");
                            System.out.print("\nPress Enter to return to main menu...");
                            scanner.nextLine();
                        } else {
                            System.out.println("\n=================================");
                            System.out.println("           LOGIN PAGE            ");
                            System.out.println("=================================");
                            
                            System.out.print("Enter username: ");
                            String loginUsername = scanner.nextLine();
                            
                            System.out.print("Enter password: ");
                            String loginPassword = scanner.nextLine();
                            
                            System.out.println("\n---------------------------------");
                            boolean loginSuccess = loginSystem.loginUser(loginUsername, loginPassword);
                            System.out.println(loginSystem.returnLoginStatus());
                            System.out.println("=================================");
                            
                            if (loginSuccess) {
                                System.out.println("\n✓ You are now logged in to the Chat App!");
                                System.out.println("✓ Welcome to your dashboard!");
                                // You can add chat functionality here
                                System.out.print("\nPress Enter to return to main menu...");
                                scanner.nextLine();
                            } else {
                                System.out.print("\nPress Enter to try again...");
                                scanner.nextLine();
                            }
                        }
                        break;
                        
                    case 3:
                        System.out.println("\n=================================");
                        System.out.println("Thank you for using the Chat App!");
                        System.out.println("Goodbye!");
                        System.out.println("=================================");
                        break;
                        
                    default:
                        System.out.println("\nInvalid choice. Please enter 1, 2, or 3.");
                }
            } while (choice != 3);
        }
    }
}