package Pagepkg;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class Cartpage {

    WebDriver driver;
    WebDriverWait wait;

    public Cartpage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//*[@id=\"aspnetForm\"]/header/div[1]/div/div[3]/ul/li[3]/a/span")
    WebElement carticon;

    public void clickcarticon() {
        wait.until(ExpectedConditions.elementToBeClickable(carticon)).click();
    }

    @FindBy(xpath = "//*[@id=\"ctl00_phBody_BookCart_lvCart_imgPayment\"]")
    WebElement buybtn;

    public void clickbuybtn() {
        wait.until(ExpectedConditions.elementToBeClickable(buybtn)).click();
    }

    @FindBy(id = "ctl00_cpBody_txtNewRecipientName")
    WebElement name;

    @FindBy(id = "ctl00_cpBody_txtNewAddress")
    WebElement address;

    @FindBy(id = "ctl00_cpBody_txtNewPincode")
    WebElement pincode;

    @FindBy(id = "ctl00_cpBody_txtNewMobile")
    WebElement mobile;

    public void fillCheckoutForm(String Name, String Address, String Pincode, String Mobile) {

        wait.until(ExpectedConditions.visibilityOf(name)).clear();
        name.sendKeys(Name);

        address.clear();
        address.sendKeys(Address);

        pincode.clear();
        pincode.sendKeys(Pincode);

        mobile.clear();
        mobile.sendKeys(Mobile);
    }

    @FindBy(id = "ctl00_cpBody_ddlNewCountry")
    WebElement country;

    public void countrydropdown(int index) {
        wait.until(ExpectedConditions.elementToBeClickable(country));
        new Select(country).selectByIndex(index);
    }

    @FindBy(id = "ctl00_cpBody_ddlNewState")
    WebElement state;

    public void statedropdown(int index) {
        wait.until(ExpectedConditions.elementToBeClickable(state));
        new Select(state).selectByIndex(index);
    }

    @FindBy(id = "ctl00_cpBody_ddlNewCities")
    WebElement city;

    public void citydropdown(int index) {
        wait.until(ExpectedConditions.elementToBeClickable(city));
        new Select(city).selectByIndex(index);
    }

    @FindBy(id = "ctl00_cpBody_imgSaveNew")
    WebElement saveandcontinue;

    public void saveandcontinuebtn() {
        wait.until(ExpectedConditions.elementToBeClickable(saveandcontinue)).click();
    }
    public void screenshot() throws IOException {
    	{
    		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
    		FileHandler.copy(s,new File("C:\\Users\\aksha\\OneDrive\\Desktop\\Selenium works\\screenshot\\project.png"));
    			    	
    	}
    }
}
