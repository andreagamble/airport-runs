// ************************************
// Class: GamePlay
// Name: Andrea Gamble
// Date: Dec. 2, 2022
// 
// Purpose: This file should create an instance of the SelectFlight file (for code cleanness)
// and initiate the game start. The Adversity class will be pulled to list the adversities that 
// are randomly pulled from the file.
//
// Attributes: 

// Methods: beginGame(): initiates the SelectFlight, ReadAdvers, and Adversity files to begin
// the game simulation. It will read the adversity file and dependent on the randomly outputted number, 
// have 5 adversity methods called.
// **************************************

public class GamePlay {

	SelectFlight start;
	ReadAdvers readAd;
	Adversity advers;
	Player player;

	public void beginGame() throws Exception{

		this.start = new SelectFlight();
		this.readAd = new ReadAdvers();
		this.advers = new Adversity();

		start.selectFlight();
		adversOptions();
	}

	public void adversOptions() {
		int adversNum = readAd.readAdvers(0);
		switch(adversNum) {
		case 1:
			advers.transportation(); advers.forgotSomething(); advers.bathroomBreak(); advers.flatTire(); advers.farGate();
		case 2:
			advers.transportation(); advers.bathroomBreak();  advers.forgotSomething(); advers.longTSA(); advers.farGate();
		case 3:
			advers.transportation(); advers.forgotSomething(); advers.traffic(); advers.longTSA(); advers.farGate();
		case 4:
			advers.transportation(); advers.forgotSomething(); advers.traffic(); advers.bathroomBreak(); advers.farGate();
		case 5:
			advers.transportation(); advers.forgotSomething(); advers.flatTire(); advers.farGate();
		}	
	}
	
	public void endGame() {
		this.player = new Player();
		
		if (player.time == 0 || player.budget > 0) {
			System.out.println("Congratulations! You made your flight");
			
		} else if(player.time > 0 || player.budget == 0) {
			System.out.println("Congratulations! You made your flight");
			
		}else if ( player.time < 0 || player.budget < 0) {
				System.out.println("Game over. You didn't catch your flight.");
		
		}
	}
}









