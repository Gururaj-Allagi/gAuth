package com.trial;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import gAuthSubscriptions.pageObjects.SonicStudio_CreateUser;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class Writedatainexcell {
	

	public static void Writingdata(int rownum, int coloumnum, String text) throws IOException {
		String path = "F:\\workspace\\GAuthSubscription\\GAuthSubscription\\src\\test\\java\\gAuthSubscriptions\\testData\\TestData.xlsx";
		FileInputStream ms = new FileInputStream(path);
		Workbook wb = new XSSFWorkbook(ms);
		Sheet sheet1 = wb.getSheetAt(2);
		 Row row11 = sheet1.createRow(rownum);
		 Cell cell11 = row11.createCell(coloumnum);
		cell11.setCellValue(text);
		FileOutputStream fos = new FileOutputStream(path);
		wb.write(fos);
		fos.close();
		}
	public static String storeddata() {
		String data1="pradeepkumara";
		return data1;
	}
	
	public static void main(String[] args) throws Exception {
		Writingdata(1, 1, storeddata());
		System.out.println(" Fetched data from excell"+" "+name(1, 1));
	
	}
	
     public static String name(int i, int j) throws Exception {
		
		String project=System.getProperty("user.dir");
		//Creating a workbook
		XSSFWorkbook workbook = new XSSFWorkbook("F:\\\\workspace\\\\GAuthSubscription\\\\GAuthSubscription\\\\src\\\\test\\\\java\\\\gAuthSubscriptions\\\\testData\\\\TestData.xlsx");
		XSSFSheet sheet = workbook.getSheetAt(2);
		
		String celldata = sheet.getRow(i).getCell(j).getStringCellValue();
		
//		System.out.println(celldata);
		return celldata;
	}
	
	
	
}
  


  
	


