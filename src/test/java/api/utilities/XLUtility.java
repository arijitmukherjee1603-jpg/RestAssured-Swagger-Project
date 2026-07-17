package api.utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XLUtility {

    // Path of the Excel file
    private String path;

    FileInputStream fi;
    FileOutputStream fo;
    XSSFWorkbook workbook;
    XSSFSheet sheet;
    XSSFRow row;
    XSSFCell cell;
    CellStyle style;

    // Used to read numeric cells as normal text
    DataFormatter formatter = new DataFormatter();

    // Constructor
    public XLUtility(String path) {
        this.path = path;
    }

    // =====================================================
    // Returns total number of data rows in the sheet
    // =====================================================
    public int getRowCount(String sheetName) throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);

        sheet = workbook.getSheet(sheetName);

        int rowCount = sheet.getLastRowNum();

        workbook.close();
        fi.close();

        return rowCount;
    }

    // =====================================================
    // Returns total number of columns in a row
    // =====================================================
    public int getCellCount(String sheetName, int rowNum) throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);

        sheet = workbook.getSheet(sheetName);
        row = sheet.getRow(rowNum);

        int cellCount = 0;

        if (row != null) {

            for (int i = 0; i < row.getLastCellNum(); i++) {

                if (row.getCell(i) != null &&
                        !formatter.formatCellValue(row.getCell(i)).trim().isEmpty()) {

                    cellCount++;
                }
            }
        }

        workbook.close();
        fi.close();

        return cellCount;
    }

    // =====================================================
    // Reads data from a cell
    // =====================================================
    public String getCellData(String sheetName, int rowNum, int colNum) throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);

        sheet = workbook.getSheet(sheetName);

        String data = "";

        try {

            row = sheet.getRow(rowNum);

            if (row != null) {

                cell = row.getCell(colNum);

                if (cell != null) {

                    data = formatter.formatCellValue(cell);
                }
            }

        } catch (Exception e) {

            data = "";
        }

        workbook.close();
        fi.close();

        return data;
    }

    // =====================================================
    // Writes data into a cell
    // =====================================================
    public void setCellData(String sheetName, int rowNum, int colNum, String data) throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);

        sheet = workbook.getSheet(sheetName);

        row = sheet.getRow(rowNum);

        if (row == null)
            row = sheet.createRow(rowNum);

        cell = row.getCell(colNum);

        if (cell == null)
            cell = row.createCell(colNum);

        cell.setCellValue(data);

        fi.close();

        fo = new FileOutputStream(path);

        workbook.write(fo);

        workbook.close();
        fo.close();
    }

    // =====================================================
    // Colors a cell Green (PASS)
    // =====================================================
    public void fillGreenColor(String sheetName, int rowNum, int colNum) throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);

        sheet = workbook.getSheet(sheetName);

        row = sheet.getRow(rowNum);

        if (row == null)
            row = sheet.createRow(rowNum);

        cell = row.getCell(colNum);

        if (cell == null)
            cell = row.createCell(colNum);

        style = workbook.createCellStyle();

        style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        cell.setCellStyle(style);

        fi.close();

        fo = new FileOutputStream(path);

        workbook.write(fo);

        workbook.close();
        fo.close();
    }

    // =====================================================
    // Colors a cell Red (FAIL)
    // =====================================================
    public void fillRedColor(String sheetName, int rowNum, int colNum) throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);

        sheet = workbook.getSheet(sheetName);

        row = sheet.getRow(rowNum);

        if (row == null)
            row = sheet.createRow(rowNum);

        cell = row.getCell(colNum);

        if (cell == null)
            cell = row.createCell(colNum);

        style = workbook.createCellStyle();

        style.setFillForegroundColor(IndexedColors.RED.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        cell.setCellStyle(style);

        fi.close();

        fo = new FileOutputStream(path);

        workbook.write(fo);

        workbook.close();
        fo.close();
    }
}