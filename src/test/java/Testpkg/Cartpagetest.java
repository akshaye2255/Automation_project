package Testpkg;

import java.io.IOException;

import org.testng.annotations.Test;
import Basepkg.Baseclass;

public class Cartpagetest extends Baseclass {

    @Test(priority = 1)
    public void clickcarticon() {
        cartsobj.clickcarticon();
        System.out.println("Cart icon clicked successfully");
    }

    @Test(priority = 2)
    public void clickbuybtn() {
        cartsobj.clickbuybtn();
        System.out.println("Buy button clicked successfully");
    }

    @Test(priority = 3)
    public void fillCheckoutFormTest() {
        cartsobj.fillCheckoutForm( "John", "Gandhi Nagar Street", "12345", "0987654321");
    //    System.out.println("Checkout form filled");
    }

    @Test(priority = 4)
    public void countrydropdown() {
        cartsobj.countrydropdown(1);
        System.out.println("Country selected");
    }

    @Test(priority = 5)
    public void statedropdown() {
        cartsobj.statedropdown(1);
        System.out.println("State selected");
    }

    @Test(priority = 6)
    public void citydropdown() {
        cartsobj.citydropdown(1);
        System.out.println("City selected");
        System.out.println("Form filled successfully");
    }
    @Test(priority = 7)
    public void saveandcontinuebtn() {
        cartsobj.saveandcontinuebtn();
    }
    @Test(priority = 8) 
    public void screenshotTest() throws IOException 
    { 
    	cartsobj.screenshot();
    	System.out.println("Screenshot taken successfully"); }
}
