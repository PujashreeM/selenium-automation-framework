package com.demo.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtils {

    private Workbook workbook;
    private Sheet sheet;
    private DataFormatter formatter = new DataFormatter();

    // Constructor: Load Excel file and sheet
    public ExcelUtils(String filePath, String sheetName) throws Exception {
        try {
            FileInputStream fis = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet '" + sheetName + "' not found in file: " + filePath);
            }
        } catch (IOException e) {
            throw new RuntimeException("❌ Unable to load Excel file: " + filePath);
        }
    }

    // Method to get total row count
    public int getRowCount() {
        return sheet.getPhysicalNumberOfRows();
    }

    // Method to get data from a cell in String format
    public String getCellData(int row, int col) {
        Row r = sheet.getRow(row);
        if (r == null) return "";

        Cell cell = r.getCell(col);
        if (cell == null) return "";

        return formatter.formatCellValue(cell);
    }

    // Convert entire sheet to Object[][]
    public Object[][] getData() {
        int rowCount = getRowCount();
        int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

        Object[][] data = new Object[rowCount - 1][colCount];

        for (int i = 1; i < rowCount; i++) {  // start from 1 to skip header
            for (int j = 0; j < colCount; j++) {
                data[i - 1][j] = getCellData(i, j);
            }
        }

        return data;
    }
}
