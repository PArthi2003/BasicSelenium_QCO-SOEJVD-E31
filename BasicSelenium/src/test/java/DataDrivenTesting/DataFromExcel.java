package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		//step 1:- Create object for fileInputStream
		FileInputStream fis = new FileInputStream("./src/test/resources/TestScriptData.xlsx");
		
		//step 2:- open the excel in readable format
		 Workbook Wb = WorkbookFactory.create(fis);
		 
		 //step 3:- Get the control sheet
		 Sheet sh = Wb.getSheet("Arthi");
		 
		 //step 4:- Get the control row
		 Row row = sh.getRow(0);
		 
		 //step 5:- Get the control of cell
		 Cell cell = row.getCell(0);
		 
		 //step 6:- Read the value
		 String BROWSER = cell.getStringCellValue();
		 
		 //step 7:- close the workbook
		 Wb.close();
		 System.out.println(BROWSER);
		 
		 
	
		

	}

}
