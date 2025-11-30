package utility;

import org.openqa.selenium.By;

import baseClass.BaseInit;

public class MyLibrary extends BaseInit{

	public static void signIN(String email, String password)
	{
		isElementPresent("lnk_logyourselfin_linkText").click();
		isElementPresent("txt_emailAddress_name").sendKeys(email);
		isElementPresent("txt_password_name").sendKeys(password);
		isElementPresent("btn_signin_id").click();

	}
	
	public static void signOUT()
	{
		isElementPresent("lnk_logoff_linkText").click();
		isElementPresent("lnk_continue_id").click();
		
	}
	
	public static boolean checkTestSuiteExecution(ExcelFileReader allmodules, String testSuiteID, String sheetName)
	{
		int rows = allmodules.totalRow(sheetName);
		
		for(int row=1;row<rows;row++)
		{
			String testsuiteName = allmodules.getData(sheetName, row, 0);
			
			if(testsuiteName.equalsIgnoreCase(testSuiteID))
			{
				String exemode = allmodules.getData(sheetName, row, 2);
				
				if(exemode.equalsIgnoreCase("y"))
					return true;
				else
					return false;
			}
		}
		return false;
	}
	

	public static boolean checkTestCaseExecution(ExcelFileReader module, String testCaseID, String sheetName)
	{
		int rows = module.totalRow(sheetName);
		
		for(int row=1;row<rows;row++)
		{
			String testCaseName = module.getData(sheetName, row, 0);
			
			if(testCaseName.equalsIgnoreCase(testCaseID))
			{
				String exemode = module.getData(sheetName, row, 2);
				
				if(exemode.equalsIgnoreCase("y"))
					
					return true;
				else
					return false;
			}
		}
		return false;
	}

	public static Object[][] getTestData(ExcelFileReader data,String sheetName)
	{
		int cols = data.totalColumn(sheetName);
		int rows = data.totalRow(sheetName);
		
		Object[][] myData = new Object[rows-1][cols];
		
		for(int row=1;row<rows;row++)
		{
			for(int col=0;col<cols;col++)
			{
				myData[row-1][col] = data.getData(sheetName, row, col);
			}
		}
		
		return myData;
	}
	
	
	
}
