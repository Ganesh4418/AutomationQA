
package com.demowebshop.utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelUtils {

    private static final String FILE_PATH =
            "src/test/resources/testdata/TestData.xlsx";

    // Read test data from Excel

    public static String[] getTestData(
            String sheetName,
            String testCaseId) {

        try (FileInputStream file =
                     new FileInputStream(FILE_PATH);

             Workbook workbook =
                     new XSSFWorkbook(file)) {

            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {

                throw new IllegalArgumentException(
                        "Sheet not found: " + sheetName
                );
            }

            DataFormatter formatter =
                    new DataFormatter();

            Row header = sheet.getRow(0);

            int expectedColumn =
                    findColumn(header, "ExpectedResult");

            for (int i = 1;
                 i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                String id = formatter.formatCellValue(
                        row.getCell(0)
                );

                if (id.equals(testCaseId)) {

                    String[] data =
                            new String[expectedColumn];

                    for (int j = 1;
                         j <= expectedColumn; j++) {

                        data[j - 1] =
                                formatter.formatCellValue(
                                        row.getCell(j)
                                );
                    }

                    return data;
                }
            }

            throw new IllegalArgumentException(
                    "Test case not found: " + testCaseId
            );

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to read Excel file", e
            );
        }
    }

    // Update execution result

    public static synchronized void updateTestResult(
            String sheetName,
            String testCaseId,
            String actualResult,
            String testStatus) {

        try {

            Workbook workbook;

            try (FileInputStream file =
                         new FileInputStream(FILE_PATH)) {

                workbook = new XSSFWorkbook(file);
            }

            try (workbook) {

                Sheet sheet =
                        workbook.getSheet(sheetName);

                if (sheet == null) {

                    throw new IllegalArgumentException(
                            "Sheet not found: " + sheetName
                    );
                }

                Row header = sheet.getRow(0);

                int actualColumn =
                        findColumn(header, "ActualResult");

                int statusColumn =
                        findColumn(header, "TestStatus");

                DataFormatter formatter =
                        new DataFormatter();

                boolean found = false;

                for (int i = 1;
                     i <= sheet.getLastRowNum(); i++) {

                    Row row = sheet.getRow(i);

                    if (row == null) {
                        continue;
                    }

                    String id =
                            formatter.formatCellValue(
                                    row.getCell(0)
                            );

                    if (id.equals(testCaseId)) {

                        Cell actualCell =
                                getOrCreateCell(
                                        row, actualColumn
                                );

                        actualCell.setCellValue(
                                actualResult
                        );

                        Cell statusCell =
                                getOrCreateCell(
                                        row, statusColumn
                                );

                        statusCell.setCellValue(
                                testStatus
                        );

                        applyStatusStyle(
                                workbook,
                                statusCell,
                                testStatus
                        );

                        found = true;

                        break;
                    }
                }

                if (!found) {

                    throw new IllegalArgumentException(
                            "Test case not found: "
                                    + testCaseId
                    );
                }

                try (FileOutputStream output =
                             new FileOutputStream(FILE_PATH)) {

                    workbook.write(output);
                }

                System.out.println(
                        "Excel updated: "
                                + testCaseId
                                + " - " + testStatus
                );
            }

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to update Excel file", e
            );
        }
    }

    // Find column using header name

    private static int findColumn(
            Row header,
            String columnName) {

        DataFormatter formatter =
                new DataFormatter();

        for (int i = 0;
             i < header.getLastCellNum(); i++) {

            String value =
                    formatter.formatCellValue(
                            header.getCell(i)
                    );

            if (value.trim()
                    .equalsIgnoreCase(columnName)) {

                return i;
            }
        }

        throw new IllegalArgumentException(
                "Column not found: " + columnName
        );
    }

    // Retrieve or create cell

    private static Cell getOrCreateCell(
            Row row,
            int columnIndex) {

        Cell cell = row.getCell(columnIndex);

        if (cell == null) {

            cell = row.createCell(columnIndex);
        }

        return cell;
    }

    // Apply Pass/Fail formatting

    private static void applyStatusStyle(
            Workbook workbook,
            Cell cell,
            String status) {

        CellStyle style =
                workbook.createCellStyle();

        style.cloneStyleFrom(cell.getCellStyle());

        Font font = workbook.createFont();

        font.setBold(true);

        font.setColor(
                IndexedColors.WHITE.getIndex()
        );

        style.setFont(font);

        style.setAlignment(
                HorizontalAlignment.CENTER
        );

        if ("Pass".equalsIgnoreCase(status)) {

            style.setFillForegroundColor(
                    IndexedColors.GREEN.getIndex()
            );

        } else if ("Fail".equalsIgnoreCase(status)) {

            style.setFillForegroundColor(
                    IndexedColors.RED.getIndex()
            );

        } else {

            style.setFillForegroundColor(
                    IndexedColors.GREY_50_PERCENT.getIndex()
            );
        }

        style.setFillPattern(
                FillPatternType.SOLID_FOREGROUND
        );

        cell.setCellStyle(style);
    }
}
