package Pages;

import Utilities.LogUtils;
import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class P03_CartPage {
    private final By pricesOfSelectedProductsLocator = By.xpath("//button[.='Remove']//preceding-sibling::div[@class='inventory_item_price']");
    private final By checkoutButton = By.id("checkout");
    private final WebDriver driver;
    float totalPrice = 0;

    public P03_CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTotalPriceOfCartPage() {
        try {
            List<WebElement> pricesOfSelectedProducts = driver.findElements(pricesOfSelectedProductsLocator);
            for (int i = 1; i <= pricesOfSelectedProducts.size(); i++) {
                By elements = By.xpath("(//button[.='Remove']//preceding-sibling::div[@class='inventory_item_price'])[" + i + "]");
                String fulltext = Utility.getText(driver, elements);
                totalPrice += Float.parseFloat(fulltext.replace("$", ""));
            }
            LogUtils.info("Total price " + totalPrice);
            return totalPrice + "";
        } catch (Exception e) {
            LogUtils.error(e.getMessage());
            return "0";
        }
    }

    public boolean comparingPrices(String price) {
        return getTotalPriceOfCartPage().equals(price);
    }

    public P04_checkoutPage clickOnCheckoutButton() {
        Utility.clickOnElement(driver, checkoutButton);
        return new P04_checkoutPage(driver);
    }
}