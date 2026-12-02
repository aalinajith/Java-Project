package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.Swagpagepg;
import pagepkg.Inventorypage;

public class Inventorytest extends BaseClass {

    @Test
    public void verifyinventory() throws InterruptedException
    {
         Swagpagepg ob = new Swagpagepg(driver);

        ob.setvalues("standard_user", "secret_sauce");

        ob.loginbutton();

        Thread.sleep(3000);

        Inventorypage ob1 = new Inventorypage(driver);

        boolean actual = ob1.isProductsDisplayed();

        Assert.assertTrue(actual, "Products text is not visible");

        ob1.addtocart();

        Thread.sleep(2000);

        ob1.clickcart();

        Thread.sleep(2000);
    }
}
