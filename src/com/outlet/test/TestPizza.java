package com.outlet.test;

import java.text.ParseException;
import java.util.Scanner;
import com.outlet.exception.NoPizzaFoundException;
import com.outlet.exception.PizzaAlreadyExistsException;
import com.outlet.view.CustomerView;



public class TestPizza {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your choice: ");
		System.out.println("1.Array\n2.ArrayList\n3.HashSet\n4.HashMap\n");
		int factory=sc.nextInt();
		CustomerView view=new CustomerView(factory);
		int choice;
		do {
		System.out.println("1. Add Pizza Details And Store\n2.Display Pizza Details By Name\n"
				+ "3. Print Pizza Names By Size\n4.Exit\n");
		choice=sc.nextInt();
		switch(choice) {
		//add pizza
		case 1:
			try {
				view.addPizzaDetailsAndStore();
			} catch (PizzaAlreadyExistsException|ParseException e) {
				System.out.println(e.getMessage());
			}
			break;
			
		//to display details by name
		case 2:
			try {
				view.displayPizzaDetailsByName();
			} catch (NoPizzaFoundException e) {
				System.out.println(e.getMessage());
			}
			break;
			
		//to print pizza names by size
		case 3:
			try {
				view.printPizzaNamesBySize();
			} catch (NoPizzaFoundException e) {
				System.out.println(e.getMessage());
			}
			break;
		//exit
		case 4:
			System.out.println("Thank you visiting....");
			break;
		}
		}while(choice!=4);
		
		sc.close();
	}


}
