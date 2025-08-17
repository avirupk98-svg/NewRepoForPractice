package com.generic.fileutility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility 
{
    public Object[][] getMultipleDataFromExcel(String path, String sheetName) 
            throws EncryptedDocumentException, IOException
    {
        FileInputStream fis = new FileInputStream(path);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet(sheetName);
        int row=sh.getLastRowNum();
        

        return null;  // later fill with 2D array
    }
}
