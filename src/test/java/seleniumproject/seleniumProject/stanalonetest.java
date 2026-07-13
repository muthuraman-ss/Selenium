
package seleniumproject.seleniumProject;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class stanalonetest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String product_name ="ZARA COAT 3";
	
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.id("userEmail")).sendKeys("anshika@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Iamking@000");
		driver.findElement(By.id("login")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
//		wait.until(ExpectedConditions.alertIsPresent());
//		driver.switchTo().alert().accept();
		wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		WebElement pro = products.stream().filter(product -> 
		product.findElement(By.cssSelector("b")).getText().equals(product_name)).findFirst().orElse(null);
		
		pro.findElement(By.xpath(".//div[@class='card-body']/button[2]")).click();
			
		
		wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
		wait.until(
				
				ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
		
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		List<WebElement> Cartproduct = driver.findElements(By.cssSelector(".cartSection h3"));
		boolean match = Cartproduct.stream().anyMatch(s -> s.getText().equalsIgnoreCase(product_name));
		Assert.assertTrue(match);
		
		driver.findElement(By.xpath("//li[@class='totalRow']//button")).click();
		
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder = 'Select Country']")), "india").build().perform();
		driver.findElement(By.xpath("//button[contains(.,'India')][2]")).click();
		driver.findElement(By.xpath("//div[@class='actions']/a")).click();
		
		String message = driver.findElement(By.className("hero-primary")).getText();
		String actual_msg = "Thankyou for the order.";
		Assert.assertTrue(message.equalsIgnoreCase(actual_msg));
		driver.close();
		

	}

}
