package testpkg;
import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.Swagpagepg;
import pagepkg.Inventorypage;
import pagepkg.Cartpage;
import pagepkg.Checkoutpage;

public class Checkouttest extends BaseClass {

    @Test
    public void verifycheckout() throws InterruptedException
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

        ob3.setvalues("Aalin", "Ajith", "695001");

        ob3.clickcontinue();

        Thread.sleep(2000);
    }
}

