package utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReader {

    public static Object[][] getTestData() throws IOException {

        String filePath = "src/test/resources/testdata/Kavitha-27-11-26 (2).xlsx";
        FileInputStream file = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(file);

        System.out.println("Available Excel Sheets:");

        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            System.out.println("[" + workbook.getSheetName(i) + "]");
        }

        Sheet sheet = workbook.getSheet("Test Data");

        if (sheet == null) {
            throw new RuntimeException("Test Data sheet not found!");
        }
        int rowCount = sheet.getLastRowNum();
        int columnCount = 6;

        Object[][] data = new Object[rowCount][columnCount];

        for (int i = 1; i <= rowCount; i++) {
            Row row = sheet.getRow(i);

            for (int j = 0; j < columnCount; j++) {
                Cell cell = row.getCell(j);

                data[i - 1][j] = cell == null
                        ? ""
                        : cell.toString();
            }
        }

        workbook.close();
        file.close();

        return data;
    }
}
