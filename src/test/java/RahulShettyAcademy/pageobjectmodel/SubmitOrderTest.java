package RahulShettyAcademy.pageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SubmitOrderTest {

    WebDriver driver;

    public SubmitOrderTest(WebDriver driver)
    {
        // initialization                               //constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);    //pagfactory doesnt know about the driver. when we call initElemnets method, construction of pagefactory will trigger 
    }
     //WebElement userEmail= driver.findElement(By.id("userEmail"));    //same step we writing in page factory model (@findby)
		//pagefactory
    @FindBy(id="userEmail")
    WebElement Email;
     
    @FindBy(id="userPassword")
    WebElement passwordEle;
     
    @FindBy(id="login")
    WebElement submit;
    
    public void LoginApplication(String email, String password)
    {
    	Email.sendKeys(email);
    	passwordEle.sendKeys(password);
    submit.click();
    }
    public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");

    } 
	}


