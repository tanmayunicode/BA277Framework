package module2;

import org.openqa.selenium.Keys;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import utility.MyLibrary;

public class TC3_SearchProducts extends ParentModule2{

	@BeforeTest
	public void checkTestCase()
	{
		boolean output = MyLibrary.checkTestCaseExecution(module2, this.getClass().getSimpleName(), "TestCase");
	
		if(!output)
		{
			throw new SkipException("Execution mode of the test case "+this.getClass().getSimpleName()+" is set to NO");
		}
	}
	
	@Test(dataProvider = "getTestData")
	public void testTC3_SearchProducts(String keywords) throws InterruptedException
	{
		driver.get(url);
		isElementPresent("txt_keywords_name").sendKeys(keywords);
		Thread.sleep(1000);
		isElementPresent("txt_keywords_name").sendKeys(Keys.ENTER);
		
		
	}
	
	@DataProvider
	public Object[][] getTestData()
	{
		return MyLibrary.getTestData(module2, "TC3_SearchProducts");
	}
}
