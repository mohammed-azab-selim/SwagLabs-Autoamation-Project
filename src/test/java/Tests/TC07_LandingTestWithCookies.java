package Tests;

import Listeners.IInvokedMethodListenerClass;
import Listeners.ITestResultListenerClass;
import Pages.P01_LoginPage;
import Pages.P02_LandingPage;
import Utilities.DataUtils;
import Utilities.LogUtils;
import org.openqa.selenium.Cookie;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import static DriverFactory.DriverFactory.*;
import static Utilities.DataUtils.getpropertyValue;
import static Utilities.Utility.*;

@Listeners({IInvokedMethodListenerClass.class, ITestResultListenerClass.class})
public class TC07_LandingTestWithCookies {
    private final String USERNAME = DataUtils.getJsonData("validLogin", "username");
    private final String PASSWORD = DataUtils.getJsonData("validLogin", "password");
    private Set<Cookie> cookies;

    @BeforeClass
    public void login() throws IOException {
        setupDriver(getpropertyValue("environment", "Browser"));
        LogUtils.info("Edge driver is opened");
        getDriver().get(getpropertyValue("environment", "BASE_URL"));
        LogUtils.info("Page is redirected to the URL");
        getDriver().manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));
        new P01_LoginPage(getDriver())
                .enterUsername(USERNAME)
                .enterPassword(PASSWORD)
                .clickOnLoginButton();
        cookies = getAllCookies(getDriver());
        quitDriver();
    }

    @BeforeMethod
    public void setup() throws IOException {
        setupDriver(getpropertyValue("environment", "Browser"));
        LogUtils.info("Edge driver is opened");
        getDriver().get(getpropertyValue("environment", "HOME_URL"));
        LogUtils.info("Page is redirected to the URL");
        restoreSession(getDriver(), cookies);
        getDriver().navigate().refresh();
    }

    @Test
    public void checkingNumberOfSelectedProductsTC() {

        new P02_LandingPage(getDriver()).addAllProductsToCart();
        Assert.assertTrue(new P02_LandingPage(getDriver()).comparingNumberOfSelectedProductsWithCart());
        //  Assert.assertFalse(new P02_LandingPage(getDriver()).comparingNumberOfSelectedProductsWithCart());//screenshot if tc fail
    }

    @Test
    public void addingRandomProductsToCartTC() {

        new P02_LandingPage(getDriver()).addRandomProducts(3, 6);
        Assert.assertTrue(new P02_LandingPage(getDriver()).comparingNumberOfSelectedProductsWithCart());
    }

    @Test
    public void clickOnCartIcon() throws IOException {
        new P02_LandingPage(getDriver()).clickOnCartIcon();
        Assert.assertTrue(VerifyURL(getDriver(), getpropertyValue("environment", "CART_URL")));
    }

    @AfterMethod
    public void quit() {
        quitDriver();
    }

    @AfterClass
    public void deleteSession() {
        cookies.clear();
    }
}
