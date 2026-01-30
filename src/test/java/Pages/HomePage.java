package Pages;

import Steps.StepDefinition;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class HomePage extends StepDefinition {

    public HomePage(){
        PageFactory.initElements(driver,this);
    }

    @FindBy (className = "shopping_cart_link")
    public WebElement shoppingCartButton;

    @FindBy(id = "add-to-cart-sauce-labs-bike-light")
    WebElement addToCartBikeLightButton;

    @FindBy(id = "react-burger-menu-btn")
    WebElement burgerButton;

    @FindBy(id = "logout_sidebar_link")
    WebElement logoutButton;

    @FindBy(className = "shopping_cart_badge")
    public WebElement numberOfCartItemsBadge;





    //--------------------------------------------------

    public void clickOnShopingCatButton(){
        shoppingCartButton.click();
    }
    public void clickOnAddtoCartBikeLightButton(){
        addToCartBikeLightButton.click();
    }
    public void clickOnBurgerButton(){
        burgerButton.click();
    }
    public void clickOnLogoutButton(){
        logoutButton.click();
    }

    }
