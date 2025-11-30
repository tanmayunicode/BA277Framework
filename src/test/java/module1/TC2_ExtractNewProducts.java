package module1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import utility.MyLibrary;

public class TC2_ExtractNewProducts extends ParentModule1{

	@BeforeTest
	public void checkTestCase()
	{
		boolean output = MyLibrary.checkTestCaseExecution(module1, this.getClass().getSimpleName(), "TestCase");
	
		if(!output)
		{
			throw new SkipException("Execution mode of the test case "+this.getClass().getSimpleName()+" is set to NO");
		}
	}
	
	@Test
	public void testTC2_ExtractNewProducts()
	{
		driver.get(url);
		
		List<WebElement> allProducts = driver.findElements(By.xpath("//div[@class='contentContainer']/div[2]/table/tbody/tr/td/a[2]"));
	
		for(WebElement element:allProducts)
		{
			logs.info(element.getText());
		}
	
	}
}
