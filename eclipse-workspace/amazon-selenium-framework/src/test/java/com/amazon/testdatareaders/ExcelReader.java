package com.amazon.testdatareaders;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {
	
	private String filepath;

	public ExcelReader(String filepath) {
		
		this.filepath=filepath;
	}
	public List<String>getFieldNamesFromExcel(String sheetName) throws IOException{
		List<String>fieldNames=new ArrayList<>();
		try {
			FileInputStream fileInputStream= new FileInputStream(filepath);
			XSSFWorkbook workbook= new XSSFWorkbook(fileInputStream);
			Sheet sheet= new Sheet(sheetName);
			int rows= new sheet.getPhysicalNumberofRows();
			for(int row =1;row<rows;row++) {
				fieldNames.add(sheet.getRow(row).getCell(0).getStringCellValue());
			}
			workbook.close();
			fileInputStream.close();
			
		}catch(IOException e) {
			System.err.println("IOException when reading the Excel File : "+e.getMessage());
			e.printStackTrace();
		}catch(Exception e) {
			System.err.println("An Unexpected Error Occur : "+e.getMessage());
			e.printStackTrace();
		
	}
		return fieldNames;
}
}