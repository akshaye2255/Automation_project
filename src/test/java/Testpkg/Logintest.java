package Testpkg;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.testng.annotations.Test;
import Basepkg.Baseclass;
import org.apache.poi.ss.usermodel.DataFormatter;

public class Logintest extends Baseclass {

    @Test
    public void loginTest() throws Exception {

        FileInputStream f = new FileInputStream("C:\\Users\\aksha\\Downloads\\testdatas.xlsx");
        XSSFWorkbook wb = new XSSFWorkbook(f);
        XSSFSheet sh = wb.getSheet("login");

        DataFormatter df = new DataFormatter();   // string conversion

        int rowcount = sh.getLastRowNum();

        for (int i = 1; i <= rowcount; i++) {
        	
        	loginobj.setsignin();
            Thread.sleep(1500);

           // driver.navigate().refresh();
          //  Thread.sleep(2000);
            

            String username = df.formatCellValue(sh.getRow(i).getCell(0));
            String password = df.formatCellValue(sh.getRow(i).getCell(1));

            System.out.println("username=" + username);
            System.out.println("password=" + password);

            loginobj.setUsername(username);
            loginobj.setPassword(password);
            loginobj.clicksignin();

            Thread.sleep(2000);

            String expurl = "https://www.bookswagon.com/myaccount.aspx";
            String acturl = driver.getCurrentUrl();

            if (expurl.equals(acturl)) {
                System.out.println("Login successfully");
              
            } else {
                System.out.println("Login Failed");
            }
        }

        
    }
}