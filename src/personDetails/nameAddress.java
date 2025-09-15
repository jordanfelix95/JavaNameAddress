package personDetails;

import java.util.Scanner;

public class nameAddress {

	public static void main(String[] args) {
		
		//Establishes the scanner object for user input.
		Scanner scnr = new Scanner(System.in);
		
		//Person variables we care about.
		String fName;
		String lName;
		String address;
		String city;
		String zip;
		
		
		//Call and response between application and user.
		System.out.println("Please enter your favorite fictional characters' first name:");
		fName = scnr.next();
		
		System.out.println("Please enter their last name:");
		lName = scnr.next();
		
		System.out.println("Next, please enter their Street address:");
		//Changes the scanner to capture the entirety of the next entry.
		scnr.nextLine();
		address = scnr.nextLine();
		
		System.out.println("Please enter their city:");
		city = scnr.nextLine();
		
		System.out.println("Finally, enter in their zip code:");
		zip = scnr.nextLine();

		//The output of all provided variables.
		System.out.println("You entered the following information on your favorite fictional character.");
		System.out.println("Their first name: " + fName);
		System.out.println("Their last name: " + lName);
		System.out.println("Their address: " + address);
		System.out.println("Their city: " + city);
		System.out.println("Their zip code: " + zip);
		
	}

}
