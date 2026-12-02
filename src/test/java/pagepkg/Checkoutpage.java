package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkoutpage {

    WebDriver driver;

    @FindBy(id="first-name")
    WebElement firstname;

    @FindBy(id="last-name")
    WebElement lastname;

    @FindBy(id="postal-code")
    WebElement postalcode;

    @FindBy(id="continue")
    WebElement continuebutton;

    public Checkoutpage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void setvalues(String fname, String lname, String pcode)
    {
        firstname.sendKeys(fname);
        lastname.sendKeys(lname);
        postalcode.sendKeys(pcode);
    }

    public void clickcontinue()
    {
        continuebutton.click();
    }
}
