package simplePkg;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ReadExcelFile
{

	public static void readexceldata() throws Exception
	{
		File f = new File("C:\\TestData\\userdata.xlsx");
		
		FileInputStream fis = new FileInputStream(f);
		
		//new excel data - XSSF Class
		
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sh1 = wb.getSheet("Sheet2");
		
		//using for loop
		
		int nr = sh1.getPhysicalNumberOfRows();
		System.out.println(nr);  //2
		
		for(int i=0; i<nr ; i++)
		{
			XSSFRow row = sh1.getRow(i);
			
			int nc = row.getPhysicalNumberOfCells();
			
			for(int j=0; j<nc; j++ )
			{
				XSSFCell col = row.getCell(j);
				
				if(col.getCellType()==CellType.STRING)
				{
					System.out.print(col.getStringCellValue() + "      ");
				}
				
				else if(col.getCellType()==CellType.NUMERIC) 
				{
					System.out.print(col.getNumericCellValue() + "      ");
				}
				
				else if(col.getCellType()==CellType.BOOLEAN) 
				{
					System.out.print(col.getBooleanCellValue() + "      ");
				}
			
			}
			
			System.out.println();
		}
		
		
		/*
		//First Row
		XSSFRow row1 = sh1.getRow(0);
		
		XSSFCell col1 = row1.getCell(0);
		System.out.print(col1.getStringCellValue() + "      ");
	
		XSSFCell col2 = row1.getCell(1);
		System.out.print(col2.getStringCellValue() + "      ");
		
		System.out.println();
		
		//second Row
				XSSFRow row2 = sh1.getRow(1);
				
				XSSFCell col21 = row2.getCell(0);
				System.out.print(col21.getStringCellValue() + "      ");
			
				XSSFCell col22 = row2.getCell(1);
				System.out.print(col22.getStringCellValue() + "      ");

				XSSFCell col23 = row2.getCell(2);
				System.out.print(col23.getStringCellValue() + "      ");
		*/
	}
	
	public static void main(String[] args) throws Exception 
	{
	
		readexceldata();
	}
}
