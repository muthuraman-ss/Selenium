package seleniumproject.seleniumProject;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import ExtentReporterNG.ExtentReporting;
import TestComponents.BaseTest;

public class ExtendReport extends BaseTest{
	
	@Test(dataProvider ="getData")
	public void getTitle(HashMap<String, String> input) throws IOException {
//		LandingPage obj = LaunchApplication();
		
		ExtentReports extent = ExtentReporting.ExtendReportconfig();
		extent.createTest("getTitle"); 
		obj.landingpage_login(input.get("email"), input.get("password"));
		extent.flush();
		 
		}
	
	
	
	
	@DataProvider	
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data = getJsonDataMap(System.getProperty("user.dir")+ "\\src\\test\\java\\Data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
	}