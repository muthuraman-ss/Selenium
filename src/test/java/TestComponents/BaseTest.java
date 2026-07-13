package TestComponents;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import seleniumproject.seleniumProject.LandingPage;

public class BaseTest {
	public WebDriver driver ;
	public LandingPage obj;
	
	public WebDriver initializeDriver() throws IOException {
		
		Properties prop = new Properties();
		FileInputStream frc = new FileInputStream(System.getProperty("user.dir")+ "\\src\\main\\java\\Resources\\globaldata.properties");
		prop.load(frc);
		
		
		String browserName = System.getProperty("browser")!= null ? System.getProperty("browser") : prop.getProperty("browser");
		
		if(browserName.contains("chrome"))
			
		{	ChromeOptions options = new ChromeOptions();
			if(browserName.contains("headless")) {
				options.addArguments("--headless=new");
				options.addArguments("--window-size=1440,900");
				options.addArguments("--disable-gpu");
				
			}
			driver = new ChromeDriver(options);
			
		
			
			
		}
		else if(browserName.equalsIgnoreCase("edge")){
			driver = new EdgeDriver();
		}
		driver.get("https://rahulshettyacademy.com/client");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		return driver;
	}
	public List<HashMap<String, String>> getJsonDataMap(String filePath) throws IOException{
			
			//read json and convert to String
			String jsonContent = FileUtils.readFileToString(new File(filePath),
					StandardCharsets.UTF_8);
			
	//		String to Hashmap 
			ObjectMapper mapper = new ObjectMapper();
			List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){});
			return data;
		}
	
	public String getScreenShot(String testCaseName, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File destination_file = new File(System.getProperty("user.dir")+ "//reports//"+ testCaseName + ".png");
		FileUtils.copyFile(src, destination_file);
		return System.getProperty("user.dir")+ "//reports//"+ testCaseName + ".png";
		
	}
	
	@BeforeMethod(alwaysRun = true)
	public LandingPage LaunchApplication() throws IOException {
		driver = initializeDriver();
		obj = new LandingPage(driver);
		obj.goUrl();
		return obj;
	}
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		driver.quit();
	}
	
}
