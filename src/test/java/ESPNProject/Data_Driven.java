package ESPNProject;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Data_Driven {
	
	public String readData(int row,int column ) throws IOException
	{
 
		String path ="C:\\nandu\\DataDriven.xlsx";
		
 
		File read = new File(path);
 
		FileInputStream fis = new FileInputStream(read);
 
		XSSFWorkbook wb = new XSSFWorkbook(fis);
 
		XSSFSheet sheet = wb.getSheet("ESPN");
 
		DataFormatter df = new DataFormatter();
 
		String reading = df.formatCellValue(sheet.getRow(row).getCell(column));
 
		return reading;
 
 
	}

}
