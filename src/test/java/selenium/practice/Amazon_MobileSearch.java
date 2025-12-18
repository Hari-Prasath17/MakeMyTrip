package selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Amazon_MobileSearch {
      WebDriver driver;

      public void browserLaunch() {
          driver = new ChromeDriver();
          driver.manage().window().maximize();
    }
    public void getAmazon(String URL) {
          driver.get(URL);
          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
          System.out.println("Amazon Website has Opened");
    }
    public void searchMobile() {
         WebElement searchBox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
        searchBox.sendKeys("Mobiles", Keys.ENTER);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
         System.out.println("Mobiles list pages has been displayed");
      }
      public void nextPage() {
          WebElement sm=driver.findElement(By.xpath("//span[text()='See more']"));
          sm.click();
          WebElement phone=driver.findElement(By.xpath("//span[text()='OPPO']"));
          phone.click();
          System.out.println("Navigated towards OPPO mobiles screen");
          WebElement model=driver.findElement(By.xpath("//span[contains(text(),'Luminous Blue,8 GB RAM, 128 GB Storage')]"));
          model.click();
          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
          System.out.println("Model has been selected");
      }
      public void closeBrowser() {
          driver.quit();
      }
    public static void main(String[] args) {
        Amazon_MobileSearch ams = new Amazon_MobileSearch();
        ams.browserLaunch();
        ams.getAmazon("https://www.amazon.in/");
        ams.searchMobile();
        ams.nextPage();
        ams.closeBrowser();
    }
}
