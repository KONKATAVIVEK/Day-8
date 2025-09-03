package com.codegnan.controlstatements;

import java.util.Scanner;

public class Atmexample {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in); 
		double balance=50000;//initial account balance
		int pin=1234;
		int enteredPin;
		System.out.println("enter ur pin..");
		enteredPin = scanner.nextInt();
		if(enteredPin !=pin) {
			System.out.println("incorrect pin.Existing");
		    return;
	}
	int choice;
    System.out.println("||=======================||");
	System.out.println("||====ATM menu===================||");
	System.out.println("||======1.check balance=================||");
    System.out.println("||========2.deposit===============||");
    System.out.println("||========3.withdraw===============||");
    System.out.println("||========4.exit===============||");
    System.out.println("enter your choice");
    choice=scanner.nextInt();
    switch(choice) {
    case 1:
    	System.out.println("enter your balance:$"+balance);
    	break;
    case 2:
    	System.out.println("enter deposit amount:");
    	double deposit=scanner.nextDouble();
    	if (deposit%100!=0) {
    		System.out.println("please enter multiples of hundred like 700,1000");
    	}else {
    		if (deposit<500) {
    			System.out.println("please deposit more than 500 hundred");
    		}else {
    			balance+=deposit;
    			System.out.println("Deposited $"+ deposit+"amount successfully.."+ "new balance:"+balance);
    		}
    	}
    	break;
    case 3:
    	System.out.println("enter withdraw amount");
    	double withdraw=scanner.nextDouble();
    	if (withdraw%100!=0) {
    		System.out.println("please withdraw multiples of hundred like 700,1000");
    	}else {
    		if(withdraw<500) {
    			System.out.println("please withdraw more than 500 rupees");
    		}else {
    			if(withdraw>balance) {
    				System.out.println("insufficient funds");
    			}else {
    				balance=withdraw;
    				System.out.println("amount withdrawn successfully"+withdraw +"updated balance is" +balance);
    			}
    		}
    	}
    	break;
    case 4:
    	System.out.println("existing.. thank you for using ATM");
    	break;
    	default:
    		System.out.println("invalid choice.please choose a valid option(1-4");
    		break;
        }
    while(choice!=4);
		scanner.close();
    }
}
