package Testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;
import Basepkg.Baseclass;

public class Homepagetest extends Baseclass {

 //   @Test(priority = 1)
  //  public void titlecheck() {

    //    String exptitle = "Online Bookstore | Buy Books Online | Read Books Online";
    //    String acttitle = homeobj.titlevalidation();

    //    Assert.assertEquals(acttitle, exptitle, "Title verification failed");
    //    System.out.println("Title verification successful");
    	@Test(priority = 1)
    	public void urlcheck() {

    	    String expurl = "https://www.bookswagon.com/myaccount.aspx";
    	    String acturl = homeobj.urlvalidation();

    	    Assert.assertEquals(acturl, expurl, "URL verification failed");
    	    System.out.println("URL verification success");
    	}

  //  }

    @Test(priority = 2)
    public void mousehoverAndClickBudget() {

        homeobj.hoverBooksIcon();
        homeobj.clickbooksbudget();

        System.out.println("Books budget clicked successfully");
    }

    @Test(priority = 3)
    public void dropdownTest() {

        homeobj.dropdownhandle(0);
        System.out.println("Dropdown handled successfully");
    }
    @Test(priority = 4)
    public void bookselect() {

        homeobj.clickbook();
        System.out.println("book selected successfully");
    }
    @Test(priority = 6)
    public void dropdownquantityAndaddtocart() {

        homeobj.quantitydropdown(1);
        System.out.println("quantity Dropdown handled successfully");
        homeobj.addtocart();
        System.out.println("add tho cart  successfully");


    
}
}