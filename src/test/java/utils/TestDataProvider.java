package utils;

import org.testng.annotations.DataProvider;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TestDataProvider {
    @DataProvider(name = "sauceDemoLoginData")
    public static Object[][] getSauceDemoLoginData() throws IOException {

        Object[][] allData = ExcelReader.getTestData();

        List<Object[]> sauceDemoData = new ArrayList<>();

        for (Object[] row : allData) {

            if (row[1].toString().equalsIgnoreCase("SauceDemo")) {
                sauceDemoData.add(row);
            }
        }

        return sauceDemoData.toArray(new Object[0][]);
    }

    @DataProvider(name = "internetLoginData")
    public static Object[][] getInternetLoginData() throws IOException {

        Object[][] allData = ExcelReader.getTestData();

        List<Object[]> internetData = new ArrayList<>();

        for (Object[] row : allData) {

            if (row[1].toString().equalsIgnoreCase("The Internet")) {
                internetData.add(row);
            }
        }

        return internetData.toArray(new Object[0][]);
    }

}
