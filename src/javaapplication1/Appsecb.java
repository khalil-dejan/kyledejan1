package javaapplication1;

import java.util.Scanner;



public class Appsecb {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("HELLO WELCOME TO THE SYSTEM!");
            System.out.println("What do you feel doing today? ");
            System.out.println("1. Banking");
            System.out.println("2. Doctors Appointment");
            System.out.println("3. Shopping");
            
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            
            switch(choice){
                case 1:
                    bankingClass bc = new bankingClass();
                    int attempts = 0;
                    boolean loggedIn = false;
                    
                    while (attempts < 3 && !loggedIn) {
                        System.out.println("Enter your Account No: ");
                        int accountNo = sc.nextInt();
                        
                        System.out.println("Enter your Pin: ");
                        int pin = sc.nextInt();
                        
                        if (bc.verifyAccount(accountNo, pin)) {
                            System.out.println("LOGIN SUCCESS");
                            loggedIn = true;
                        } else {
                            attempts++;
                            System.out.println("INVALID ACCOUNT! Attempt " + attempts + " of 3.");
                            if (attempts == 3) {
                                System.out.println("Too many failed attempts. Access denied.");
                            }
                        }
                    }
                    break;
                    
                case 2:
                    System.out.println("Doctors Appointment feature coming soon...");
                    break;
                    
                case 3:
                    System.out.println("Shopping feature coming soon...");
                    break;
                    
                default:
                    System.out.println("Invalid Selection!");
            }
        }
    }
}


class bankingClass {
    public boolean verifyAccount(int accountNo, int pin) {
        return accountNo == 2005 && pin == 111905;
    }
}
