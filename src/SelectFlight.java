// ************************************
// Class: SelectFlight
// Name: Andrea Gamble
// Date: Dec. 2, 2022
// 
// Purpose: Creates instances of the ReadFlights file 
// to read the file upon user input.
//
// Attributes: flight: ReadFlights ; advers: ReadAdvers
//
// Methods: selectFlight(): initializes the ReadFlights file being
// called. Uses the imported scanner to welcome the player and ask them for their selection 
// of flight number. The player's selection is turned into a number and for each number, the
// program will read the external file to display a random start time, flight time, and budget.
//
// displayAdversities(): initializes the ReadAdvers file to display a random number based on what
// is selected from the external file.
// **************************************

import java.util.Scanner;

public class SelectFlight {

	ReadFlights flight;
	ReadAdvers advers;

	public void selectFlight() {

		this.flight = new ReadFlights();
		System.out.println("Welcome Player.\rSelect a Flight Number (1,2,3,4,5): ");
		Scanner input = new Scanner(System.in);

		if(input.hasNext()) {

			String message = input.next(); 
			int num = Integer.parseInt(message);

			for (num = 1; num < 2; num ++) { 
				System.out.println();
				flight.readFlights(num, num, num);
				System.out.println();
				displayAdvers();
			}
		} //input.close();
	}

	public void displayAdvers() {

		this.advers = new ReadAdvers();
		System.out.println("Given the Start Time, Flight Time, and Budget, your goal is to catch your flight without running out of money or going over time.");
		advers.readAdvers(0);	
	}
}

