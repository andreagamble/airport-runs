// ************************************
// Class: Player
// Name: Andrea Gamble
// Date: Dec. 2, 2022
// 
// Purpose: this class will be used to update th players time and budget upon their
//			selection of adversity. 
//
// Attributes: 
//
// Methods: updateTime(): this method should create an instance of the StartTimes file to 
// pull the original time and update it as necessary based on the option selected from adversity.
//
//			updateBudget(): this method should create an instance of the Budget file to 
// pull the original budget and update it as necessary based on the option selected from adversity.
// **************************************


public class Player {
	
	int time;
	int budget;
	ReadFlights player;
	
	public void updates() {
	}
	
	public int updateTime() {
		
		return time;
	}
	
	public int updateBudget() {
		
		return budget;
	}

	// *********** Setters and Getters ****************
	
	
	public int getTime() {
		return time;
	}

	public void setTime(int time) {
		this.time = time;
	}

	public int getBudget() {
		return budget;
	}

	public void setBudget(int budget) {
		this.budget = budget;
	}
	
	
}