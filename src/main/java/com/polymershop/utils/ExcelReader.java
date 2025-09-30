package com.polymershop.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReader {
    private static final String TEST_DATA_PATH = "src/test/resources/testdata/";

    public static Object[][] getTestData(String fileName, String sheetName) {
        try (FileInputStream fis = new FileInputStream(TEST_DATA_PATH + fileName);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                LoggerUtil.error("Sheet '" + sheetName + "' not found in workbook");
                throw new RuntimeException("Sheet '" + sheetName + "' not found in workbook");
            }

            int rowCount = sheet.getLastRowNum();
            int colCount = sheet.getRow(0).getLastCellNum();

            Object[][] data = new Object[rowCount][colCount];

            for (int i = 1; i <= rowCount; i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    for (int j = 0; j < colCount; j++) {
                        Cell cell = row.getCell(j);
                        data[i-1][j] = getCellValue(cell);
                    }
                }
            }
            return data;
        } catch (IOException e) {
            LoggerUtil.error("Error reading Excel file: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private static String getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                }
                return String.valueOf(cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }
