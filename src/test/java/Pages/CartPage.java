package Pages;

import Steps.StepDefinition;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends StepDefinition {

    public CartPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "continue-shopping")
    WebElement continueShoppingButton;
    @FindBy(linkText = "Sauce Labs Bike Light")
    public WebElement bikeLightItem;

    //----------------------------------------

    public void clickOnContinueShoppingButton(){
        continueShoppingButton.click();
    }

}

