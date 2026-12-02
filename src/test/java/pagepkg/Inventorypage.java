package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Inventorypage {

    WebDriver driver;

    @FindBy(xpath="//span[text()='Products']")
    WebElement products;

    @FindBy(id="add-to-cart-sauce-labs-backpack")
    WebElement addtocart;

    @FindBy(className="shopping_cart_link")
    WebElement cart;

    public Inventorypage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isProductsDisplayed()
    {
        return products.isDisplayed();
    }

    public void addtocart()
    {
        addtocart.click();
    }

    public void clickcart()
    {
        cart.click();
    }
}
