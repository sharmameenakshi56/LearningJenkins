package com.Ecommerce.genericUtility;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtilty {

	FileInputStream file;
	Workbook book;
	Sheet sheet;
	Object[][] data;

	public String readExcel(String excelPath, String sheetName, int rowNo, int cellNo) {
		try {
			file = new FileInputStream(excelPath);
			book = WorkbookFactory.create(file);
			sheet = book.getSheet(sheetName);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sheet.getRow(rowNo).getCell(cellNo).getStringCellValue();
	}

	public Object[][] readMultipleData(String excelPath, String sheetName) {
		try {
			file = new FileInputStream(excelPath);
			book = WorkbookFactory.create(file);
			sheet = book.getSheet(sheetName);
			int row = sheet.getPhysicalNumberOfRows();
			int cell = sheet.getRow(0).getPhysicalNumberOfCells();
			data = new Object[row - 1][cell];
			for (int i = 1; i < row; i++) {
				for (int j = 0; j < cell; j++) {
					data[i - 1][j] = sheet.getRow(i).getCell(j).getStringCellValue();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return data;
	}

}
