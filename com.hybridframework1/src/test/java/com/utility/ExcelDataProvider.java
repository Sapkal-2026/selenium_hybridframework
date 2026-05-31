package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.imageio.stream.FileImageInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataProvider {

	public static XSSFWorkbook workbook;
    public static FileInputStream fins;
	
	public ExcelDataProvider(String filename) {
		
		String filepath = System.getProperty("user.dir")+"\\testData\\";
		
		System.out.println(filepath);
		try {
		File fs=new File(filepath+filename+".xlsx");
	//	System.out.println(fs);
		
		 fins=new FileInputStream(fs);
		 workbook=new XSSFWorkbook(fins);
		}
		catch(Exception e){
			//e.printStackTrace();
		  }
	}
	
	
	public static int rowCount(String sheetname) {
		return workbook.getSheet(sheetname).getLastRowNum();
		
	}
	
	public static int colCount(String sheetname,int row) {
		return workbook.getSheet(sheetname).getRow(row).getLastCellNum();
		
	}
	
	public static String getStringCellData(String sheetname,int row,int column) {
		return workbook.getSheet(sheetname).getRow(row).getCell(column).getStringCellValue();
		
	}
	public static double getNumericCellData(String sheetname,int row,int column) {
		return workbook.getSheet(sheetname).getRow(row).getCell(column).getNumericCellValue();
		
	}
	
/*	public static void main(String[] args){	
			
		new ExcelDataProvider("OrangeHrm");
		System.out.print(rowCount("login"));
		System.out.print(colCount("login",0));
		
	
		 String r0c0= getStringCellData("login" ,0 ,0 );
		String r0c1= getStringCellData("login" ,0 ,1 );
	
		System.out.println(r0c0+"  "+r0c1);
		
		String r1c0=getStringCellData("login" ,1 ,0 );
		String r1c1=getStringCellData("login" ,1 ,1 );
		
		System.out.println(r1c0+"  "+r1c1);
	  
	}*/
}
