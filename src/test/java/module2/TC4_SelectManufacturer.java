package module2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import utility.MyLibrary;

public class TC4_SelectManufacturer extends ParentModule2{

	@BeforeTest
	public void checkTestCase()
	{
		boolean output = MyLibrary.checkTestCaseExecution(module2, this.getClass().getSimpleName(), "TestCase");
	
		if(!output)
		{
			throw new SkipException("Execution mode of the test case "+this.getClass().getSimpleName()+" is set to NO");
		}
	}
	
	@Test
	public void testTC4_SelectManufacturer()
	{
		driver.get(url);
		WebElement manufacturer = isElementPresent("dd_manufacturers_name");
		List<WebElement> manuValues = manufacturer.findElements(By.tagName("option"));
		
		for(WebElement element:manuValues)
		{
			if(element.getText().equalsIgnoreCase("Sony"))
			{
				element.click();
				break;
			}
		}
		
	}
}
