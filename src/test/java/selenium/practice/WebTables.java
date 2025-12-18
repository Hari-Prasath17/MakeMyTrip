package selenium.practice;

import Utility.Base_Class;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WebTables extends Base_Class {
    static WebDriver driver=browserStart();
    WebDriverWait wait;

    public void countryTable(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String allRows="//table//tr";

        List<WebElement> table=driver.findElements(By.xpath(allRows));
        List<WebElement> countries=wait.until(ExpectedConditions.visibilityOfAllElements(table));
        for (int i = 1; i < 11; i++) {
            WebElement row=countries.get(i);
            List<WebElement> cells=row.findElements(By.xpath("./td"));
            for (int j = 0; j < cells.size() ; j++) {
                WebElement countryName=cells.get(j);
                String name=countryName.getText();
                System.out.print(name+" ");
            }
            System.out.println();
            System.out.println("*******************************************************");
        }
    }

    public static void main(String[] args) {
        WebTables wt = new WebTables();
        openPage("https://cosmocode.io/automation-practice-webTable/");
        windowManagement();
        setWaits(5);
        wt.countryTable();
        closeBrowser();
    }
}
