package seleniumproject.seleniumProject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ReusableComponents.AbstractComponents;

public class ProductCatlog extends AbstractComponents{
	WebDriver driver;
	
	public ProductCatlog(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	//List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
	
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	By productsBy = By.cssSelector(".mb-3");
	By addToCart = By.xpath(".//div[@class='card-body']/button[2]");
	By toastMessage =By.id("toast-container");
	By spinner = By.cssSelector(".ng-animating");
	
	public List<WebElement> getProductList(){
		waitForElementToApper(productsBy);
		return products;
	}
	
	public WebElement getProductByName(String product_name) {
		WebElement productItem = getProductList().stream().filter(product -> 
		product.findElement(By.cssSelector("b")).getText().equals(product_name)).findFirst().orElse(null);
		return productItem;
	}
	
	public void addProductToCart(String product_name) {
		WebElement productItem = getProductByName(product_name);
		productItem.findElement(addToCart).click();
		waitForElementToApper(toastMessage);
		waitForElementToDisapper(spinner);
	}
}
