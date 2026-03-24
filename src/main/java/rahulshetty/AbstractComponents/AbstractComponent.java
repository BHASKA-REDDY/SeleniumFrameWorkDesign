package rahulshetty.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class AbstractComponent {
 
    WebDriver driver;

    public AbstractComponent(WebDriver driver)
    {
        this.driver = driver;
    }

    @FindBy(css="[routerlink*='myorders']")
	
    WebElement orderHeader;

    public void waitForElementToAppear(By findBy)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
    }

    public void waitForWebElementToAppear(WebElement element)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitForElementToDisappear(WebElement element)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.invisibilityOf(element));
    }

    @FindBy(css="[routerlink*='myorders']")
    WebElement orderHeader1;

    public OrdersPage goToOrdersPage()
    {
        orderHeader.click();
        OrdersPage ordersPage = new OrdersPage(driver);
        return ordersPage;
    }
}