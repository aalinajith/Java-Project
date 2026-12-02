package testpkg;
import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.Swagpagepg;
import pagepkg.Inventorypage;
import pagepkg.Cartpage;

public class Carttest extends BaseClass {

    @Test
    public void verifycart() throws InterruptedException
    {
        Swagpagepg ob = new Swagpagepg(driver);

        ob.setvalues("standard_user", "secret_sauce");

        ob.loginbutton();

        Thread.sleep(3000);

        Inventorypage ob1 = new Inventorypage(driver);

        ob1.addtocart();

        ob1.clickcart();

        Thread.sleep(2000);

        Cartpage ob2 = new Cartpage(driver);

        boolean actual = ob2.isYourCartDisplayed();

        Assert.assertTrue(actual, "Your Cart text is not visible");

        ob2.clickcheckout();

        Thread.sleep(2000);
    }
}
