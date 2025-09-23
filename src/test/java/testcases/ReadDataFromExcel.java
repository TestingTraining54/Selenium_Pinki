package testcases;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadDataFromExcel {
/*
 * Apache POI - for reading data from excel
 * .xlsx
 * XSSFWorkbook
 * XSSFSheet
 * XSSFRow
 * XSSFCell
 * 
 * .xls
 * HSSFWorkbook
 * HSSFSheet
 * HSSFRow
 * HSSFCell
 * 
 * 
 */
	public static void main(String[] args) throws IOException {
		XSSFWorkbook wb = new XSSFWorkbook("./src/test/resources/data/testData.xlsx");
		XSSFSheet sheet = wb.getSheet("login");
		int noOfRows=sheet.getPhysicalNumberOfRows();//3 - 0 1 2
		int noOfCols=sheet.getRow(0).getLastCellNum();//2 - 0 1
		System.out.println(noOfRows + " " + noOfCols);
		
		/*
		 * String row0col0Value=sheet.getRow(0).getCell(0).getStringCellValue();
		 * System.out.println(row0col0Value); String
		 * row0col1Value=sheet.getRow(0).getCell(1).getStringCellValue();
		 * System.out.println(row0col1Value);
		 */
		
		for(int row=0;row<noOfRows;row++) {
			for(int col=0;col<noOfCols;col++) {
				System.out.print(sheet.getRow(row).getCell(col).getStringCellValue() + " ");
			}
			System.out.println();
		}
	}

}
