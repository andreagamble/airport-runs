// ************************************
// Class: ReadFile
// Name: Andrea Gamble
// Date: Dec. 2, 2022
// 
// Purpose: read column 2 of the external file.
//
// Attributes: 

// Methods: readFlights(int startTime, int flightTime, int budget):
// creates three strings responsible for reading columns 0, 1 and 2
// csv file. It will then turn those string into numbers to randomize 
// the output selection. This should return one number from columns 0, 
// 1, and 2 of the file.
// 
// String[] column(int col, String file, String character): this creates an array list so
// that only one number is pulled, instead of the entire column. This method works with 
// readBdget(int budget) to read the file.
// **************************************

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class ReadFlights {

	public void readFlights(int startTime, int flightTime, int budget) {

	try {	
		int[] flights = new int[3];
		
		String[] start = column(0, "Airport Runs.csv", ",");
		String[] flight = column(1, "Airport Runs.csv", ",");
		String[] budgt = column(2, "Airport Runs.csv", ",");
		
		int randomFlight = (int)(5* Math.random())+0;

		for(int j = 0; j < 1; j++) {
			
			flights[0] = Integer.parseInt(start[randomFlight]);
			flights[1] = Integer.parseInt(flight[randomFlight]);
			flights[2] = Integer.parseInt(budgt[randomFlight]);
			
			System.out.println("Start Time: " + flights[0]+ "\rFlight Time: " + flights[1] + "\rBudget: " + flights[2]);
		}
		
	} catch(Exception e ) { System.out.println("Number Format not Accepted. Try again. "); }
	}
	private static String[] column(int col, String file, String character) {

		String[] data;
		String lineCol;

		ArrayList<String> flightCol = new ArrayList<String>();

		try {

			FileReader fr = new FileReader(file);
			BufferedReader br = new BufferedReader(fr);

			while ((lineCol = br.readLine()) != null) {

				data = lineCol.split(character);
				flightCol.add(data[col]);

			} } catch (Exception e) { e.printStackTrace(); }

		return flightCol.toArray(new String[0]);
	}
}