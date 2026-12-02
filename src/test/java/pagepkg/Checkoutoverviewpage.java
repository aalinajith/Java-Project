package pagepkg;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkoutoverviewpage {

    WebDriver driver;

    @FindBy(xpath="//span[text()='Checkout: Overview']")
    WebElement overview;

    @FindBy(id="finish")
    WebElement finish;

    public Checkoutoverviewpage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isOverviewDisplayed()
    {
        return overview.isDisplayed();
    }

    public void clickfinish()
    {
        finish.click();
    }
}
