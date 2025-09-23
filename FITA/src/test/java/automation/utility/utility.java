package automation.utility;
import org.testng.Reporter;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//import org.testng.reporters.*;
import automation.drivers.seleniumDriver;
public class utility {

	
	static String filepath="D:\\FITA_Selenium_work_space\\FITA\\src\\test\\java\\automation\\excelfiles\\Credentials.xlsx";
	public static XSSFCell getinput() throws IOException{
		XSSFCell value = null;
		try{
			File file = new File(filepath);
			FileInputStream stream =new FileInputStream(file);
			XSSFWorkbook workbook =new XSSFWorkbook(stream);
			XSSFSheet sheet = workbook.getSheetAt(0);
			value =sheet.getRow(0).getCell(0);
			
			return value;
			
		}catch(IOException e) {
			
		}
		return value;
	}
	public static void generatereport(String msg) {
		Reporter.log(msg);
	}
	
}
