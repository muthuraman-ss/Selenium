package seleniumproject.seleniumProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ReusableComponents.AbstractComponents;

public class CheckoutPage extends AbstractComponents{
	WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(css="[placeholder = 'Select Country']")
	WebElement country;
	
	@FindBy(xpath="//div[@class='actions']/a")
	WebElement submit;
	
	@FindBy(xpath="//button[contains(.,'India')][2]")
	WebElement clickCountry;
	
	By results = By.cssSelector(".ta-results");
	
	public  void selectCountry(String Countryname) {
		Actions a = new Actions(driver);
		a.sendKeys(country, Countryname).build().perform();
		waitForElementToApper(results);
		clickCountry.click();
		
	}
	
	public ConformationPage submitOrder() {
		submit.click();
		ConformationPage ConformationPage_obj = new ConformationPage(driver);
		return ConformationPage_obj;
	}
	

}
