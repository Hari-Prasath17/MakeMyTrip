package selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;

public class Demo_Use {
    WebDriver driver;

    public void broswer_Launch(String URL) {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(URL);
//       WebElement cart = driver.findElement(By.xpath("//span[@id='nav-cart-count']"));
//       cart.click();
    }
    public void wishList(){
        Actions action = new Actions(driver);
        WebElement acclist=driver.findElement(By.xpath("//span[contains(text(),'Account & Lists')]"));
        action.moveToElement(acclist).perform();
        WebElement wishlink=driver.findElement(By.xpath("//span[text()='Create a Wish List']"));
        wishlink.click();

    }
    public void closeBrowser(){
        driver.quit();
    }

    public static void main(String[] args) {
        Demo_Use d = new Demo_Use();
        d.broswer_Launch("https://www.amazon.in/");
        d.wishList();
        d.closeBrowser();
    }
}
