package Pagepkg;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpage {

    WebDriver driver;
    WebDriverWait wait;

    public Loginpage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    By signinlink = By.xpath("//*[@id=\"aspnetForm\"]/header/div[1]/div/div[3]/ul/li[1]/a");

    By email = By.xpath("//*[@id=\"ctl00_phBody_SignIn_txtEmail\"]");
    By password = By.xpath("//*[@id=\"ctl00_phBody_SignIn_txtPassword\"]");
    By signinbtn = By.xpath("//*[@id=\"ctl00_phBody_SignIn_btnLogin\"]");

   public void setsignin() {
        driver.findElement(signinlink).click();

    }

    public void setUsername(String mail) {
        driver.findElement(email).sendKeys(mail);
    }

    public void setPassword(String pwd) {
        driver.findElement(password).sendKeys(pwd);
    }

    public void clicksignin() {
        driver.findElement(signinbtn).click();
    }
}
