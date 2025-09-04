// ************************************
// Class: Adversity
// Name: Andrea Gamble
// Date: Dec. 2, 2022
// 
// Purpose: hold the methods for each adversity description, as well as creating an
// instance for updating the time and budget.
//
// Attributes: updateTime: player ; updateBudget: Player

// Methods: callAdversities(): this will be used to displaye each method in the file. 
// This is used for when SelectFlight will call this class. The methods are as follows:
//
// transportation()
// forgotSomething()
// traffic()
// flatTire()
// bathroomBreak()
// checkpoint()
// longTSA()
// farGate()
// **************************************

import java.util.Scanner;

public class Adversity {
	
	public void transportation() {

		Scanner user = new Scanner(System.in);
		System.out.println("Select Transportation Method: Drive or Uber? ");
		String transport = user.next();

		if(transport.toLowerCase().equals("drive")) {

			System.out.println("Driving will take 45 minutes at no cost");

			//updateTime.setTime(time-45);

		} else if (transport.toLowerCase().equals("uber")){
			
			System.out.println("Uber will cost $50 for 25 minutes");
			//updateTime.setTime(time-25);
			//updateBudget.setBudget(budget-50);

		} else { System.out.println("Invalid Input. Please try again. "); }
		
	}
	public void forgotSomething() {

		Scanner user = new Scanner(System.in);
		System.out.println("\rYou forgot something at home. ");
		System.out.println("Select an Option: Go Back or Leave it? ");
		String forgotSomething = user.nextLine();

		if(forgotSomething.toLowerCase().equals("go back" )) {

			System.out.println("Going home will take 10 minutes at no cost. ");
			//updateTime.setTime(time-10);	

		} else if (forgotSomething.toLowerCase().equals("leave it")) {

			System.out.println("Leave it will cost $20 to re-purchase with no time penalty. ");
			//updateBudget.setBudget(budget-20);

		} else { System.out.println("Invalid Input. Please try again. "); } 
	}
	public void traffic() {

		Scanner user = new Scanner(System.in);
		System.out.println("\rYou ran into some traffic on the way to the airport. ");
		System.out.println("Select an Option: Wait or Ride the Shoulder? ");
		String traffic = user.nextLine();

		if (traffic.toLowerCase().equals( "wait" )) {

			System.out.println("Wait will take 25 minutes at no cost. ");
			//updateTime.setTime(time-25);	
		}
		else if (traffic.toLowerCase().equals("ride the shoulder")) {

			System.out.println("Riding the Shoulder will costs $50 for a ticket with a 5 minute time penalty. ");
			//updateTime.setTime(time-5);
			//updateBudget.setBudget(budget-50);

		} else { System.out.println("Invalid Input. Please try again. "); } 
	}

	public void flatTire() {

		Scanner user = new Scanner(System.in);
		System.out.println("Oh no! You got a flat tire! ");
		System.out.println("Select an Option: Call for Help or Leave Car? ");
		String flatTire = user.nextLine();

		if(flatTire.toLowerCase().equals("call for help" )) {

			System.out.println("Calling for Help takes 25 minutes at no cost. ");
			//updateTime.setTime(time-25);

		} else if (flatTire.toLowerCase().equals("leave car")) {

			System.out.println("Leaving you Car will cost $45 for towing with a 5 minute time penalty.");
			//updateTime.setTime(time-5);
			//updateBudget.setBudget(budget-45);

		} else { System.out.println("Invalid Input. Please try again. "); } 
	}

	public void bathroomBreak() {

		Scanner user = new Scanner(System.in);
		System.out.println("All that water got to you. A bathroom break is a must. ");
		System.out.println("Select an Option: Stop or Hold it? ");
		String bathroomBreak = user.nextLine();

		if(bathroomBreak.toLowerCase().equals("stop" )) {

			System.out.println("Stopping will take 20 minutes at no cost. ");
			//updateTime.setTime(time-20);	

		} else if (bathroomBreak.toLowerCase().equals("hold it")) {

			System.out.println("Hold it will cost $60 for a car clean up with no time penalty. ");
			//updateBudget.setBudget(budget-60);

		} else { System.out.println("Invalid Input. Please try again. "); }	
	}

	public void checkpoint() {

		Scanner user = new Scanner(System.in);
		System.out.println("You have reached the checkpoint.  ");
		System.out.println("Select an Option: Start Over or Continue? ");
		String checkPoint = user.nextLine();
	}

	public void longTSA() {

		Scanner user = new Scanner(System.in);
		System.out.println("The TSA line is pretty long. ");
		System.out.println("Select an Option: Wait or Priority Check? ");
		String longTSA = user.nextLine();

		if(longTSA.toLowerCase().equals("wait" )) {

			System.out.println("Waiting will take 40 minutes at no cost. ");
			//updateTime.setTime(time-40);

		} else if (longTSA.toLowerCase().equals("priority check")) {

			System.out.println("Priority Check will cost $85 for towing with a 15 minute time penalty.");
			//updateTime.setTime(time-15);
			//updateBudget.setBudget(budget-85);

		} else { System.out.println("Invalid Input. Please try again. "); }
		
	}

	public void farGate() {

		Scanner user = new Scanner(System.in);
		System.out.println("You got your gate number, but the gate is at the other end of the airport. ");
		System.out.println("Select an Option: Walk or Catch a Ride? ");
		String farGate = user.nextLine();

		if (farGate.toLowerCase().equals("walk" )) {

			System.out.println("Walking will take 10 minutes at no cost. ");
			//updateTime.setTime(time-10);	

		} else if (farGate.toLowerCase().equals("catch a ride")) {

			System.out.println("Leave Car will cost $10 for a tip with a 2 minute time penalty.");
			//updateTime.setTime(time-2);
			//updateBudget.setBudget(budget-10);

		} else { System.out.println("Invalid Input. Please try again. "); }
		
	}
}






