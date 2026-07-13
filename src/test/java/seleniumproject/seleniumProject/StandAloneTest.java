package seleniumproject.seleniumProject;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import TestComponents.BaseTest;

public class StandAloneTest extends BaseTest{
//	String product_name ="ZARA COAT 3";
	@Test(dataProvider = "getdata", groups= {"Purchase"})
	public void Tests(HashMap<String , String> input) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		
		
		
//		LandingPage obj = LaunchApplication();
		
		ProductCatlog ProductCatlog_obj = obj.landingpage_login(input.get("email"),input.get("password"));
			
		List <WebElement> products = ProductCatlog_obj.getProductList();
		
		ProductCatlog_obj.addProductToCart(input.get("product_name"));
		
		Thread.sleep(3000);
		CartPage CartPage_obj = ProductCatlog_obj.Cartpage_click();
		CartPage_obj.getCartList();
		CartPage_obj.match_item(input.get("product_name"));
		
		
		CheckoutPage CheckoutPage_obj = CartPage_obj.checkoutclick();
		CheckoutPage_obj.selectCountry("india");
		
		Thread.sleep(3000);
		ConformationPage ConformationPage_obj = CheckoutPage_obj.submitOrder();
		Thread.sleep(3000);
		String message = ConformationPage_obj.verifyConfirmationMessage();
		
		Assert.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));
//		driver.close();
	}
	
	
	@Test(dependsOnMethods= {"Tests"})
	public void OrderHistrytest() {
		String product_name ="ZARA COAT 3";
		
		ProductCatlog ProductCatlog_obj = obj.landingpage_login("muthuraman@gamil.com", "Muthu@@@123");
		
		OrderPage OrderPage_obj = ProductCatlog_obj.OrderPage_click();
		Assert.assertTrue(OrderPage_obj.verifyProductName(product_name));
		//verifyProductName
		
		
	}
	
	@DataProvider
	public Object[][]getdata() throws IOException {

		
		List<HashMap<String,String>> data = getJsonDataMap(System.getProperty("user.dir")+ "\\src\\test\\java\\Data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};	
		
//		Object[][] data = new  Object[3][3];
//		data[0][0] = "muthuraman@gamil.com";
//		data[0][1] = "Muthu@@@123";
//		data[0][2] = "ZARA COAT 3";
//		
//		data[1][0] = "seconduser";
//		data[1][1] = "Muthu@@@123";
//		data[1][2] = "ZARA COAT 3";
//		
//		data[2][0] = "thirduser";
//		data[2][1] = "Muthu@@@123";
//		data[2][2] = "ZARA COAT 3";
		
//		HashMap <String,String> map = new HashMap <String,String>();
//		map.put("email", "muthuraman@gamil.com");
//		map.put("password", "Muthu@@@123");
//		map.put("product_name", "ZARA COAT 3");
//		HashMap <String,String> map1 = new HashMap <String,String>();
//		map1.put("email", "muthuraman@gamil.com");
//		map1.put("password", "Muthu@@@123");
//		map1.put("product_name", "ZARA COAT 3");
	}

}
