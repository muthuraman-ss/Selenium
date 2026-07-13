package seleniumproject.seleniumProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ReusableComponents.AbstractComponents;

public class LandingPage extends AbstractComponents{
	WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement passwordEle;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement ErorMsg;
	
	
	public ProductCatlog landingpage_login(String username, String password) {
		userEmail.sendKeys(username);
		passwordEle.sendKeys(password);
		submit.click();
		
		ProductCatlog ProductCatlog_obj = new ProductCatlog(driver);
		return ProductCatlog_obj;
	}
	
	public void goUrl() {
		driver.get("https://rahulshettyacademy.com/client");
	}
	public String getErrorMesssage() {
		waitForwebElementToApper(ErorMsg);
		return ErorMsg.getText();
	}
}
