package Pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage {

    WebDriver driver;
    WebDriverWait wait;

    public Homepage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

  //  public String titlevalidation() {
   //     return driver.getTitle();
  //  }
    public String urlvalidation() {
        return driver.getCurrentUrl();
    }


    @FindBy(xpath = "//*[@id='aspnetForm']/nav/div/div/div/ul/li[1]/a")
    WebElement booksIcon;

    public void hoverBooksIcon() {
        wait.until(ExpectedConditions.visibilityOf(booksIcon)); 
        Actions act = new Actions(driver);
        act.moveToElement(booksIcon).perform();
    }

    @FindBy(xpath = "//*[@id='aspnetForm']/nav/div/div/div/ul/li[1]/div/div/div/div/div[2]/div/div[1]/dd/a[1]")
    WebElement budget;

    public void clickbooksbudget() {
        wait.until(ExpectedConditions.elementToBeClickable(budget)).click(); 
    }

    @FindBy(id = "ddlSort") WebElement Dropdown;

    public void dropdownhandle(int index) {
        wait.until(ExpectedConditions.visibilityOf(Dropdown)); 
        Select sel = new Select(Dropdown);
        sel.selectByIndex(index);
    }
    @FindBy(xpath = "//*[@id=\"listpromoproduct\"]/div[2]/div/a/img") WebElement book;

    public void clickbook() {
        wait.until(ExpectedConditions.elementToBeClickable(book)).click(); 
    }
    
    @FindBy(xpath = "//*[@id=\"ctl00_phBody_ProductDetail_CartBoxWeb_ddlQty\"]") WebElement quantity;
    public void quantitydropdown(int index) {
        wait.until(ExpectedConditions.visibilityOf(quantity)); 
        Select s = new Select(quantity);
        s.selectByIndex(index);
    }
    @FindBy(xpath = "//*[@id=\"btnAddtocart\"]")
    WebElement addtocartbtn;

    public void addtocart() {
        wait.until(ExpectedConditions.elementToBeClickable(addtocartbtn)).click(); 

    }
 
    
}
