package rahulshetty.AbstractComponents;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrdersPage {

    WebDriver driver;

    public OrdersPage(WebDriver driver)
    {
        this.driver = driver;
    }

    public Boolean verifyOrderDisplay(String productName)
    {
        List<WebElement> orders =
        driver.findElements(By.cssSelector("tr td:nth-child(3)"));

        return orders.stream()
        .anyMatch(order -> order.getText().equalsIgnoreCase(productName));
    }
}