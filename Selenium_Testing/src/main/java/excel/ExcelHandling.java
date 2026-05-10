package Utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExcelHandling {

    public static List<Map<String, String>> readSheet(String fileName, String sheetName) {

        List<Map<String, String>> allRows = new ArrayList<>();

        try {
            FileInputStream file = new FileInputStream(fileName);
            XSSFWorkbook workbook = new XSSFWorkbook(file);

            XSSFSheet sheets = workbook.getSheet(sheetName);

            //SAFETY CHECK 1: Sheet exists or not
            if (sheets == null) {
                throw new RuntimeException("Sheet not found: " + sheetName);
            }

            Row headerRow = sheets.getRow(0);
            int colCount = headerRow.getLastCellNum();

            for (int r = 1; r <= sheets.getLastRowNum(); r++) {

                Row row = sheets.getRow(r);

                //SAFETY CHECK 2: Skip empty Google rows
                if (row == null) {
                    continue;
                }

                Map<String, String> rowData = new HashMap<>();

                for (int c = 0; c < colCount; c++) {
                    String key = headerRow.getCell(c).getStringCellValue();
                    Cell cell = row.getCell(c);

                    String value = (cell == null) ? "" : cell.toString();
                    rowData.put(key, value);
                }

                allRows.add(rowData);
            }

            workbook.close();
            file.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return allRows;
    }
}








