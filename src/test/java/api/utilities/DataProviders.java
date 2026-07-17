package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

    // Path of the Excel file
    String path = System.getProperty("user.dir") + "/testData/dummy.xlsx";

    @DataProvider(name = "UserData")
    public String[][] getAllData() throws IOException {

        XLUtility xl = new XLUtility(path);

        // Total rows and columns
        int totalRows = xl.getRowCount("Sheet1");
        int totalCols = xl.getCellCount("Sheet1", 0);

        // Ignore header row
        String userData[][] = new String[totalRows][totalCols];

        // Start from row 1 because row 0 contains column names
        for (int i = 1; i <= totalRows; i++) {

            for (int j = 0; j < totalCols; j++) {

                userData[i - 1][j] = xl.getCellData("Sheet1", i, j);

            }
        }

        return userData;
    }

    // Returns only usernames
    @DataProvider(name = "UserNames")
    public String[] getUserNames() throws IOException {

        XLUtility xl = new XLUtility(path);

        int totalRows = xl.getRowCount("Sheet1");

        String userNames[] = new String[totalRows];

        for (int i = 1; i <= totalRows; i++) {

            userNames[i - 1] = xl.getCellData("Sheet1", i, 1);

        }

        return userNames;
    }
}