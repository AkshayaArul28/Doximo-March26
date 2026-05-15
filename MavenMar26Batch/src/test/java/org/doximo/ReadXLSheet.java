package org.doximo;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadXLSheet {         //to read values from existing sheets

	public static void main(String[] args) throws IOException {
		// File
		File fi=new File("C:\\Users\\Admin\\eclipse-workspace\\MavenMar26Batch\\target\\aks.xlsx");
     
		//to read
		FileInputStream fis= new FileInputStream(fi); 
		                                        //fi-->ref name of file
		
		//Workbook
		Workbook w=new XSSFWorkbook(fis);
	
		//to get sheets
		Sheet s = w.getSheet("Sheet1");
	
		//to get rows
		Row r = s.getRow(1);
		System.out.println(r);
		
		//to get cell
		Cell c = r.getCell(1);
		System.out.println(c);
		
		//physical num of rows
		int numberOfRows = s.getPhysicalNumberOfRows();
		System.out.println(numberOfRows);
		
		//num of cells
		Row r1 = s.getRow(1);
		int numberOfCells = r1.getPhysicalNumberOfCells();
	    System.out.println(numberOfCells);
	}
	

}
