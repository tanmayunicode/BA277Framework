package baseClass;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.time.Duration;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import utility.ExcelFileReader;

/*
1. Initialize and load properties file
2. Launch the browser window
3. Extent Report implementation
4. Maximize browser window
5. Define Timeout
6. Initialize Logger
7. isElementPresent method
8. Object of ExcelFileReader class
*/

public class BaseInit {

	public static Properties sitedata;
	public static WebDriver driver;
	public static Logger logs;
	public static ExcelFileReader module1;
	public static ExcelFileReader module2;
	public static ExcelFileReader suite;
	public static String url;
	
	public void startUP() throws Exception
	{
		if(driver==null)
		{
		logs = Logger.getLogger("devpinoyLogger");
		
		logs.info("Properties file will be loading soon");
		sitedata = new Properties();
		FileReader fi = new FileReader("./src/test/java/propertiesData/WebsiteData.properties");
		sitedata.load(fi);
		logs.info("Properties file loades successfully");
		logs.info("Browser will be launching..");
		
		String browserVal;
		
		if(System.getProperty("browser")!=null)
		{
			browserVal = System.getProperty("browser");
		}
		else
		{
			browserVal = sitedata.getProperty("browser");
			
		}
		
		if(browserVal.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
			logs.info("Chrome Browser launched..");
			
		}
		else if(browserVal.equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
			logs.info("Firefox Browser launched..");

		}
		else if(browserVal.equalsIgnoreCase("safari"))
		{
			driver = new SafariDriver();
			logs.info("Safari Browser launched..");

		}
		else if(browserVal.equalsIgnoreCase("edge"))
		{
			driver = new EdgeDriver();
			logs.info("Edge Browser launched..");

		}
		else
		{
			System.out.println("No Browser value defined in the properties file");
		}
		
		
		if(System.getProperty("url")!=null)
		{
			String urlVal = System.getProperty("url");
			
			if(urlVal.contains("localhost"))
			{
				url = "http://localhost/uth/gadgetsgallery/catalog/";
			}
			else if(urlVal.contains("production"))
			{
				url = "http://122.170.14.195:8080/uth/gadgetsgallery/catalog/";
			}
		}
		else
		{
			url = sitedata.getProperty("url");
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		module1 = new ExcelFileReader("./src/test/java/files/Module1.xlsx");
		module2 = new ExcelFileReader("./src/test/java/files/Module2.xlsx");
		suite = new ExcelFileReader("./src/test/java/files/TestSuites.xlsx");
		}
	}
	
	public static WebElement isElementPresent(String propKey)
	{
		
		try
		{
			if(propKey.contains("xpath"))
			{
				return driver.findElement(By.xpath(sitedata.getProperty(propKey)));
			}
			else if(propKey.contains("name"))
			{
				return driver.findElement(By.name(sitedata.getProperty(propKey)));
			}
			else if(propKey.contains("linkText"))
			{
				return driver.findElement(By.linkText(sitedata.getProperty(propKey)));
			}
			else if(propKey.contains("id"))
			{
				return driver.findElement(By.id(sitedata.getProperty(propKey)));
			}
			else if(propKey.contains("tagName"))
			{
				return driver.findElement(By.tagName(sitedata.getProperty(propKey)));
			}
			
		}
		catch(Exception e)
		{
			
		}
		return null;
	}
	
	
}
