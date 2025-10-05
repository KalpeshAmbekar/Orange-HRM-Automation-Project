package utils; 
 
import java.io.FileInputStream; 
import org.apache.poi.ss.usermodel.*; 
import org.apache.poi.xssf.usermodel.XSSFWorkbook; 
 
public class ExcelUtils { 
 
    public static String getCellData(String filePath, String sheetName, int row, int col) throws Exception { 
        FileInputStream fis = new FileInputStream(filePath); 
        XSSFWorkbook wb = new XSSFWorkbook(fis); 
        Sheet sheet = wb.getSheet(sheetName); 
        String data = sheet.getRow(row).getCell(col).getStringCellValue(); 
        wb.close(); 
        return data; 
    } 
}