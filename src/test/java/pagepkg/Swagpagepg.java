	package pagepkg;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class Swagpagepg {

	    WebDriver driver;

	    @FindBy(id="user-name")
	    WebElement username;

	    @FindBy(id="password")
	    WebElement password;

	    @FindBy(id="login-button")
	    WebElement login;

	    public Swagpagepg(WebDriver driver)
	    {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void setvalues(String uname, String pwd)
	    {
	        username.sendKeys(uname);
	        password.sendKeys(pwd);
	    }

	    public void loginbutton()
	    {
	        login.click();
	    }
	}
	    
	    