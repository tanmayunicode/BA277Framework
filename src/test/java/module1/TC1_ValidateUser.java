package module1;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import utility.MyLibrary;

public class TC1_ValidateUser extends ParentModule1{

	@BeforeTest
	public void checkTestCase()
	{
		boolean output = MyLibrary.checkTestCaseExecution(module1, this.getClass().getSimpleName(), "TestCase");
		System.out.println(output);
		if(!output)
		{
			throw new SkipException("Execution mode of the test case "+this.getClass().getSimpleName()+" is set to NO");
		}
	}
	
	@Test(dataProvider = "getTestData")
	public void testTC1_ValidateUser(String email, String pwd)
	{
		driver.get(url);
		MyLibrary.signIN(email,pwd);
		
		try
		{
			isElementPresent("lnk_logoff_linkText").isDisplayed();
			logs.info("User has been logged in..");
			MyLibrary.signOUT();
			
		}
		catch(Exception e)
		{
			logs.info("Invalid email address or password");
			Assert.fail(email+"-Invalid email address or password");
		}
		
		}
	
	@DataProvider
	public Object[][] getTestData()
	{
		return MyLibrary.getTestData(module1, "TC1_ValidateUser");

	}
	
	
}
