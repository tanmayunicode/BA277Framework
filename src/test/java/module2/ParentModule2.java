package module2;

import org.testng.SkipException;
import org.testng.annotations.BeforeSuite;

import baseClass.BaseInit;
import utility.MyLibrary;

public class ParentModule2 extends BaseInit{

	@BeforeSuite
	public void checkSuite() throws Exception
	{
		startUP();
		
		boolean output = MyLibrary.checkTestSuiteExecution(suite, "Module2", "TestSuite");
	
		if(!output)
		{
			throw new SkipException("Execution mode of the test suite Module2 is set to NO");
		}
	}
	
}
