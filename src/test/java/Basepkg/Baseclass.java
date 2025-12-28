package Basepkg;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

import Pagepkg.Cartpage;
import Pagepkg.Homepage;
import Pagepkg.Loginpage;

public class Baseclass {

    public static WebDriver driver;
    public Loginpage loginobj;
    public Homepage homeobj;
    public Cartpage cartsobj;
    

    @BeforeTest
    public void setup() throws Exception {

        ChromeOptions option = new ChromeOptions();
   //     option.addArguments("--incognito");

        driver = new ChromeDriver(option);
        driver.manage().window().maximize();
        driver.get("https://www.bookswagon.com");
    }

    @BeforeMethod
    public void objmethod() {
        loginobj = new Loginpage(driver);
        homeobj=new Homepage(driver);
        cartsobj=new Cartpage(driver);
   
    }

}
