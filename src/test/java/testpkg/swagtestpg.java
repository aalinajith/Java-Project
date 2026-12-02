package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.Swagpagepg;

public class swagtestpg extends BaseClass {

    @Test
    public void verifylogin()
    {
        Swagpagepg ob = new Swagpagepg(driver);

        ob.setvalues("standard_user", "secret_sauce");

        ob.loginbutton();
    }
}