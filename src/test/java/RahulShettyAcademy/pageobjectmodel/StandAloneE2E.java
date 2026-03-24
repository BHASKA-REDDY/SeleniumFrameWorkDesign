package RahulShettyAcademy.pageobjectmodel;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import RahulShettyAcademy.SeleniumFrameWorkDesign.*;
import rahulshetty.AbstractComponents.BaseTest;
import rahulshetty.AbstractComponents.OrdersPage;

public class StandAloneE2E extends BaseTest {

    String productName = "ZARA COAT 3";

    @Test(dataProvider = "getData")
    public void submitOrderTest(HashMap<String, String> input) throws Exception {

        // 🔍 Debug input
        System.out.println("Running test with data: " + input);

        LandingPage landingPage = launchApplication();

        String email = input.get("email");
        String password = input.get("password");
        String product = input.get("productName");

        if (product == null) {
            product = productName; // fallback
        }

        String country = prop.getProperty("country");

        ProductCatalogue productCatalogue =
                landingPage.LoginApplication(email, password);

        productCatalogue.addProductToCart(product);

        CartPage cartPage = productCatalogue.goToCart();

        Boolean match = cartPage.verifyProductDisplay(product);
        Assert.assertTrue(match, "❌ Product not found in cart: " + product);

        CheckoutPage checkoutPage = cartPage.goToCheckout();

        checkoutPage.selectCountry(country);

        ConfirmationPage confirmationPage = checkoutPage.submitOrder();

        String confirmMessage = confirmationPage.getConfirmationMessage();

        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."),
                "❌ Order confirmation failed. Actual message: " + confirmMessage);

        // Save product for next test
        productName = product;
    }

    // 🔥 alwaysRun prevents skip
    @Test(dependsOnMethods = {"submitOrderTest"}, alwaysRun = true)
    public void OrderHistory() throws IOException {

        LandingPage landingPage = launchApplication();

        String email = prop.getProperty("email");
        String password = prop.getProperty("password");

        ProductCatalogue productCatalogue =
                landingPage.LoginApplication(email, password);

        OrdersPage ordersPage = productCatalogue.goToOrdersPage();

        Boolean orderFound = ordersPage.verifyOrderDisplay(productName);

        Assert.assertTrue(orderFound,
                "❌ Order not found in Order History for product: " + productName);
    }

    // 📸 Screenshot utility (can be used in listeners)
    public String getScreenshot(String testCaseName) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        String path = System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
        File file = new File(path);

        FileUtils.copyFile(source, file);
        return path;
    }

    @DataProvider
    public Object[][] getData() throws IOException {

        DataReader reader = new DataReader();
        List<HashMap<String, String>> data = reader.getJsonData();

        // ✅ Safety check
        if (data == null || data.size() == 0) {
            throw new RuntimeException("❌ No test data found in JSON");
        }

        // Dynamically handle all data
        Object[][] testData = new Object[data.size()][1];

        for (int i = 0; i < data.size(); i++) {
            testData[i][0] = data.get(i);
        }

        return testData;
    }
}