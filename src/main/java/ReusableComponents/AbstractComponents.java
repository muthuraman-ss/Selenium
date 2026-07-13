package ReusableComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import seleniumproject.seleniumProject.CartPage;
import seleniumproject.seleniumProject.OrderPage;

public class AbstractComponents {
	
	WebDriver driver;
	
    WebDriverWait wait;
    
    @FindBy(css="[routerlink*='cart']")
	WebElement cartButton;
    
    @FindBy(css="[routerlink*='myorders']")
   	WebElement orderHead;

	public AbstractComponents(WebDriver driver) {
		this.driver = driver;
		this.wait =  new WebDriverWait(driver, Duration.ofSeconds(5));
		
	}

	public void waitForElementToApper(By findBy) {
		
		wait.until(
				ExpectedConditions.visibilityOfElementLocated(findBy));
	}
public void waitForwebElementToApper(WebElement findBy) {
		
		wait.until(
				ExpectedConditions.visibilityOf(findBy));
	}

	public void waitForElementToDisapper(By findBy) {
		
		wait.until(
				ExpectedConditions.invisibilityOfElementLocated(findBy));
	}
	public CartPage Cartpage_click() {
	    wait.until(ExpectedConditions.elementToBeClickable(cartButton));

		cartButton.click();
		CartPage CartPage_obj = new CartPage(driver);
		return CartPage_obj;
	}
	
	public OrderPage OrderPage_click() {
		orderHead.click();
		OrderPage OrderPage_obj = new OrderPage(driver);
		return OrderPage_obj;
	}

}
