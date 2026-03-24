package RahulShettyAcademy.SeleniumFrameWorkDesign;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshetty.AbstractComponents.AbstractComponent;
import rahulshetty.AbstractComponents.OrdersPage;

public class ProductCatalogue extends AbstractComponent {

	WebDriver driver;

	public ProductCatalogue(WebDriver driver)
	{
		super(driver); // calling parent constructor
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css=".mb-3")
	List<WebElement> products;

	@FindBy(css="[routerlink*='cart']")
	WebElement cartButton;

	@FindBy(css="#toast-container")
	WebElement toastMessage;

	By productsBy = By.cssSelector(".mb-3");                                      //If there is no webelement then we cannot write into page factory
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By productName = By.cssSelector("b");

	public List<WebElement> getProductList()
	{
		waitForElementToAppear(productsBy);
		return products;
	}

	public WebElement getProductByName(String productname)
	{
		WebElement prod = products.stream()
		.filter(product -> product.findElement(productName).getText().equals(productname))
		.findFirst()
		.orElse(null);

		return prod;
	}

	public void addProductToCart(String productname)
	{
		WebElement prod = getProductByName(productname);
		prod.findElement(addToCart).click();

		waitForWebElementToAppear(toastMessage);
		waitForElementToDisappear(toastMessage);
	}

	public CartPage goToCart()
	{
		cartButton.click();
		return new CartPage(driver);
	}
	
	
	
}