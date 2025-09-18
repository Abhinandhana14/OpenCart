package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name="logindata")
	public Object[][] getdata() throws IOException {
		
		String path = ".\\TestData\\DataOne.xlsx"; //takeing xl file path from testdata folder
		
		Excelutils xlutils = new Excelutils(path); //create object for excelutils class
		
		int totalrows = xlutils.getRowCount("Sheet1");
		int totalcell = xlutils.getCellCount("Sheet1",1);
		
		String logindata[][] = new String[totalrows][totalcell]; //creating two dimentional array
		
		for (int i=1; i<totalrows; i++) {           // read the data (i = row, j =column)
			for (int j=0; j<totalcell; j++) {
				logindata[i-1][j] = xlutils.getCellData("Sheet1", i, j);
			}
		}
		
		return logindata; //returning two dimentioanl array
		
	}
}
