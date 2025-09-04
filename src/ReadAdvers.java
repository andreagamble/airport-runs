// ************************************
// Class: ReadAdvers
// Name: Andrea Gamble
// Date: Dec. 2, 2022
// 
// Purpose: read column 3 of the external file.
//
// Attributes: 

// Methods: readAdvers(int advers): creates a string called flights that is responsible
// for reading only column 3 of the csv file. It will then turn the string into
// a number to randomize the output selection. This should return one number from
// column 3 of the file.
// 
// String[] column(int col, String file, String character): this creates an array list so
// that only one number is pulled, instead of the entire column. This method works with 
// readBdget(int budget) to read the file.
// **************************************

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class ReadAdvers {

	public int readAdvers(int advers) {

		String[] flights = column(3, "Airport Runs.csv", ",");

		int randomFlight = (int)(4* Math.random())+0;

		for(int i = 0; i < randomFlight; i++) {

			advers = Integer.parseInt(flights[randomFlight]);
			
		} return advers;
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
