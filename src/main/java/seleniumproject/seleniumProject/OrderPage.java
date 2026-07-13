package seleniumproject.seleniumProject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ReusableComponents.AbstractComponents;

public class OrderPage extends AbstractComponents{
	WebDriver driver;
	
	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> productName;
	
	@FindBy(xpath="//li[@class='totalRow']//button")
	WebElement checkout;
	//.cartSection h3
	
	
	
	
	public boolean verifyProductName(String product_name) {
		Boolean match = productName.stream().anyMatch(s -> s.getText().equalsIgnoreCase(product_name));;
		return match;
	}
	
}
