package RahulShettyAcademy.SeleniumFrameWorkDesign;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshetty.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {

	WebDriver driver;

	public CheckoutPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css="input[placeholder='Select Country']")
	WebElement countryField;

	@FindBy(css=".ta-results button")
	List<WebElement> countries;

	@FindBy(xpath="//a[normalize-space()='Place Order']")
	WebElement placeOrder;

	public void selectCountry(String country)
	{
		countryField.sendKeys("ind");

		countries.stream()
		.filter(c -> c.getText().equalsIgnoreCase(country))
		.findFirst()
		.ifPresent(WebElement::click);
	}

	public ConfirmationPage submitOrder()
	{
		placeOrder.click();
		return new ConfirmationPage(driver);
	}
}