/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prog5121.poe;
import java.util.Scanner;

/**
 *
 * @author Student
 */
public class PROG5121POE {

    public static String registeredFirstName;
    public static String registeredLastName;
    public static String registeredUsername;
    public static String registeredPassword;
    public static String registeredCellphone;
  
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         
        System.out.println("=== USER REGISTRATION ===");
        
        System.out.print("Enter first name: ");
        String firstname = input.nextLine();
        
        System.out.print("Enter last name: ");
        String lastname = input.nextLine();
        
        System.out.print("Enter username: ");
        String username = input.nextLine();
        
        System.out.print("Enter password: ");
        String password = input.nextLine();
        
        System.out.print("Enter cellphone number:");
        String cellphone = input.nextLine();
        
        // Validate
        System.out.println(checkUsername(username));
        System.out.println(checkPassword(password));
        System.out.println(checkPhone(cellphone));
        
        if(isUsernameValid(username) && isPasswordValid(password) && isCellphoneValid(cellphone)) {
            registeredFirstName = firstname;
            registeredLastName = lastname;
            registeredUsername = username;
            registeredPassword = password;
            registeredCellphone = cellphone;
            System.out.println("\n✓ Registration successful!");
        } else {
            System.out.println("\n✗ Registration failed. Please correct the errors above.");
        }
        
        input.close();
    }
    
    // Username validation method
    static boolean isUsernameValid(String username) {
        if(username == null || username.isEmpty()) {
            return false;
        }
        return username.contains("_") && username.length() <= 5;
    }
    
    // Password validation method
    static boolean isPasswordValid(String password) {
        if(password == null || password.length() < 8) {
            return false;
        }
        
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        
        for(char c : password.toCharArray()) {
            if(Character.isUpperCase(c)) {
                hasCapital = true;
            }
            if(Character.isDigit(c)) {
                hasNumber = true;
            }
            if(!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }
        return hasCapital && hasNumber && hasSpecial;
    }
    
    // Cellphone validation method
    static boolean isCellphoneValid(String cellphone) {
        if(cellphone == null || cellphone.isEmpty()) {
            return false;
        }
        return cellphone.matches("^\\+27\\d{9}$");
    }
    
    // Check username and return message
    static String checkUsername(String username) {
        if(isUsernameValid(username)) {
            return "✓ Username successfully captured.";
        } else {
            return "✗ Username is not correctly formatted, please ensure that username contains an underscore and is no more than five characters in length.";
        }
    }
    
    // Check password and return message
    static String checkPassword(String password) {
        if(isPasswordValid(password)) {
            return "✓ Password successfully captured.";
        } else {
            return "✗ Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number and a special character.";
        }
    }
    
    // Check cellphone and return message
    static String checkPhone(String cellphone) {
        if(isCellphoneValid(cellphone)) {
            return "✓ Cellphone number successfully added.";
        } else {
            return "✗ Cellphone number incorrectly formatted or does not contain international code (+27 followed by 9 digits).";
        }
    }
}