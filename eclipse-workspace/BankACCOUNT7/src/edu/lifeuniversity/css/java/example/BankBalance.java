package edu.lifeuniversity.css.java.example;
//Calculate interest per year
//Java Course Life University
//  1/8/2026
import java.util.Scanner;
/*
* BankBalance Program
* This program prompts the user to enter their checking account balance and
* then calculates the new balance after applying interest or penalties.
* - If the account balance is non-negative, interest is added.
* - If the account is overdrawn (negative balance), an overdrawn penalty is applied.
*/
public class BankBalance {

	public static final double OVERDRAWN_PENALTY = 8.00;//CONSTANCE variable that cant be change
	 public static final double INTEREST_RATE = 0.02; // 2% annually
	 public static void main (String [] args)
	 {
	 double balance;
	 System.out.print ("Enter your checking account balance: $");
	 Scanner keyboard = new Scanner (System.in);
	 balance = keyboard.nextDouble ();
	 System.out.println ("Original balance $" + balance);
	 if (balance >= 0)
	 balance = balance + (INTEREST_RATE * balance) / 12;
	 else
	 balance = balance - OVERDRAWN_PENALTY;
	 System.out.print ("After adjusting for one month ");
	 System.out.println ("of interest and penalties,");
	 System.out.println ("your new balance is $" + balance);
	 /*
	 * The program outputs the original balance and the adjusted balance after
	 * applying interest or penalties based on the account status.
	 * This demonstrates the use of if-else statements for decision-making in Java.
	 */
	 
}
}