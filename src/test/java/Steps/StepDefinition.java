package Steps;

import Pages.CartPage;
import Pages.HomePage;
import Pages.LoginPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

import java.time.Duration;

public class StepDefinition {

    private static final Logger log = LoggerFactory.getLogger(StepDefinition.class);

    public static WebDriver driver;
    HomePage homePage;
    LoginPage loginPage;
    CartPage cartPage;


    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        loginPage = new LoginPage();
        homePage = new HomePage();
        cartPage = new CartPage();
    }

    @Given("user is on login page")
    public void userIsOnLoginPage() {
        driver.navigate().to("https://www.saucedemo.com/");
    }

    @When("user inputs username {string}")
    public void userInputsUsername(String username) {
        loginPage.inputUsername(username);
    }

    @And("user inputs password {string}")
    public void userInputsPassword(String password) {
        loginPage.inputPassword(password);
    }

    @And("user click on login")
    public void userClickOnLogin() {
        loginPage.clickLogin();
    }

    @Then("user is logged in")
    public void userIsLoggedin() throws InterruptedException {
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        Thread.sleep(1000);
        boolean isDisplayed = false;
        try {
            isDisplayed = loginPage.loginButton.isDisplayed();
        } catch (Exception e) {
            System.out.println("Login is not displayed");
        }
        Assert.assertFalse(isDisplayed);
    }




    @Given("user is on home page {string} {string}")
    public void userIsOnHomePage(String username, String password){
        driver.navigate().to("https://www.saucedemo.com/");
        loginPage.inputUsername(username);
        loginPage.inputPassword(password);
        loginPage.clickLogin();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }

    @When("user click on Sauce Labs Bike Light add to cart button")
    public void UserClickOnSauceLabsBikeLightAddToCartButton(){
        homePage.clickOnAddtoCartBikeLightButton();
    }
    @Then("item is added to shopping cart")
    public void itemIsAddedToShoppingCart(){
        Assert.assertTrue(homePage.numberOfCartItemsBadge.getText().equals("1"));
    }




    @And("user click on shopping cart button")
    public void userClickOnShoppingCartButton(){
        homePage.clickOnShopingCatButton();
    }
    @Then("user is redirected to the cart page")
    public void userIsRedirectedToTheCartPage(){
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");
    }
    @And("added item in the cart is listed")
    public void addedItemInTheCartIsListed(){
        Assert.assertTrue(cartPage.bikeLightItem.isDisplayed());
        Assert.assertTrue(cartPage.bikeLightItem.getText().equals("Sauce Labs Bike Light"));
    }





    @Given("user is on cart page {string} {string}")
    public void userIsOnCartPage(String username, String password){
        driver.navigate().to("https://www.saucedemo.com/");
        loginPage.inputUsername(username);
        loginPage.inputPassword(password);
        loginPage.clickLogin();
        homePage.clickOnShopingCatButton();
    }
    @When("user click on continue shopping button")
    public void userClickOnContinueShoppingButton(){
        cartPage.clickOnContinueShoppingButton();
    }
    @Then("user is redirected to home page")
    public void userIsRedirectedToHomePage(){
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }





    @When("user click on burger button")
    public void userClickOnBurgerButton(){
        homePage.clickOnBurgerButton();
    }
    @And("click on logout button on side bar")
    public void userClickOnLogoutButton(){
        homePage.clickOnLogoutButton();
    }
    @Then("user is logged out")
    public void userIsloggedOut(){
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
    }













}





