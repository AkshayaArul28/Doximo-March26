package org.doximo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class CreateXL {  //to create new sheet

	public static void main(String[] args) throws IOException {
		
		   // File
				File fi=new File("C:\\Users\\Admin\\eclipse-workspace\\MavenMar26Batch\\target\\newdata.xlsx");
		     
			//Workbook
				Workbook w=new XSSFWorkbook();
				
			//To create sheet
				Sheet s = w.createSheet("data");
				
			//To create row
			   Row r = s.createRow(0);
			   Row r1 = s.createRow(1);
			 
			 //To create cell
			   Cell cell = r.createCell(0);
			  Cell cell1 = r1.createCell(1);
			   
			   
			   //To set values on the cell
			   cell.setCellValue("Selenium");
			   cell1.setCellValue("Java");
			   
			   
			   
			   //to write
			   FileOutputStream fOut=new FileOutputStream(fi);
			   w.write(fOut);
			   
			   System.out.println("done");
			   
			   
				
				
				
				
				
	}

}
