package pagepkg;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cartpage {

    WebDriver driver;

    @FindBy(xpath="//span[text()='Your Cart']")
    WebElement yourcart;

    @FindBy(id="checkout")
    WebElement checkout;

    public Cartpage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isYourCartDisplayed()
    {
        return yourcart.isDisplayed();
    }

    public void clickcheckout()
    {
        checkout.click();
    }
}
