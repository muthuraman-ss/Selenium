package seleniumproject.seleniumProject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ReusableComponents.AbstractComponents;

public class CartPage extends AbstractComponents{
	WebDriver driver;
	
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(css=".cartSection h3")
	List<WebElement> cartproducts;
	
	@FindBy(xpath="//li[@class='totalRow']//button")
	WebElement checkout;
	//.cartSection h3
	
	
	public List<WebElement> getCartList(){
		return cartproducts;
	}
	
	public boolean match_item(String product_name) {
		Boolean match = getCartList().stream().anyMatch(s -> s.getText().equalsIgnoreCase(product_name));;
		return match;
	}
	public CheckoutPage checkoutclick() {
		checkout.click();
		CheckoutPage CheckoutPage_obj = new CheckoutPage(driver);
		return CheckoutPage_obj;
	}
}
