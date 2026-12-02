package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.Swagpagepg;
import pagepkg.Inventorypage;
import pagepkg.Cartpage;
import pagepkg.Checkoutpage;
import pagepkg.Checkoutoverviewpage;

public class Checkoutoverviewtest extends BaseClass {

    @Test
    public void verifyoverview() throws InterruptedException
    {
    	Swagpagepg ob = new Swagpagepg(driver);

        ob.setvalues("standard_user", "secret_sauce");

        ob.loginbutton();

        Thread.sleep(2000);

        Inventorypage ob1 = new Inventorypage(driver);

        ob1.addtocart();

        ob1.clickcart();

        Thread.sleep(2000);

        Cartpage ob2 = new Cartpage(driver);

        ob2.clickcheckout();

        Thread.sleep(2000);

        Checkoutpage ob3 = new Checkoutpage(driver);

        ob3.setvalues("Aalin", "Ajith", "695004");

        ob3.clickcontinue();

        Thread.sleep(2000);

        Checkoutoverviewpage ob4 = new Checkoutoverviewpage(driver);

        boolean actual = ob4.isOverviewDisplayed();

        Assert.assertTrue(actual, "Checkout Overview page is not displayed");

        ob4.clickfinish();

        Thread.sleep(2000);
    }
}
