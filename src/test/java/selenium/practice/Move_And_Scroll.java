package selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class Move_And_Scroll {

    WebDriver driver;
    Actions action;
    public void openChrome(String flip){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(flip);
        String head=driver.getTitle();
        System.out.println("Title of the Page is: "+head);
    }

    public void scrollMove(){
         action = new Actions(driver);
         WebElement electronics=driver.findElement(By.xpath("//span[text()='Electronics']"));
         action.moveToElement(electronics).perform();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
         WebElement lad=driver.findElement(By.linkText("Laptop and Desktop"));
         action.moveToElement(lad).perform();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
         WebElement GL=driver.findElement(By.xpath("//a[text()='Gaming Laptops']"));
         action.moveToElement(GL).click().build().perform();
         String secondPage=driver.getTitle();
         System.out.println("Title of the next Page is: "+secondPage);
         WebElement avb=driver.findElement(By.xpath("//div[text()='Availability']"));
         action.scrollToElement(avb).perform();
         avb.click();
         WebElement stock=driver.findElement(By.xpath("//div[text()='Include Out of Stock']"));
         stock.click();
         System.out.println("done");
    }
    public void closeChrome(){
        driver.quit();
    }


    public static void main(String[] args) {
         Move_And_Scroll mas = new Move_And_Scroll();
         mas.openChrome("https://www.flipkart.com/");
         mas.scrollMove();
         mas.closeChrome();
    }
}
