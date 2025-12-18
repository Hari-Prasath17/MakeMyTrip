package selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class Advanced_xPath_Use {

    WebDriver driver;

    public void openBrowser(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
   public void openAmazon(String amz) {
        driver.get(amz);
    }
    public void searchProduct(){
       WebElement sb = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
       sb.sendKeys("Mobiles", Keys.ENTER);
    }
    public void brands() {
        WebElement sm=driver.findElement(By.xpath
                ("//span[text()='Brands']/parent::div/following-sibling::ul//span[text()='See more']"));
        sm.click();
        WebElement model=driver.findElement(By.xpath("//span[text()='Lava']"));
        model.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.navigate().back();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        System.out.println("Brands success");
    }

    public void OSV(){
       WebElement sm1= driver.findElement(By.xpath
                ("//span[text()='Operating System Version']/parent::div/following-sibling::ul//span[text()='See more']"));
        sm1.click();
        WebElement version=driver.findElement(By.xpath("//span[text()='OxygenOS']"));
        version.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.navigate().back();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        System.out.println("Version success");
    }
//    public void features(){
//        WebElement sm4=driver.findElement(By.xpath
//                ("//span[text()='Features']/parent::div/following-sibling::ul//span[text()='See more']"));
//        driver.findElement(By.xpath())
//    }
    public void displayResolution(){
        WebElement sm2=driver.findElement(By.xpath
                ("//span[text()='Display Resolution']/parent::div/following-sibling::ul//span[text()='See more']"));
        sm2.click();
        WebElement display=driver.findElement(By.xpath("//span[text()='2280 x 1080']"));
        display.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.navigate().back();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        System.out.println("Resolution success");
    }
    public void cameraModes()  {
        WebElement sm3=driver.findElement(By.xpath
                ("//span[text()='Camera Modes']/parent::div/following-sibling::ul//span[text()='See more']"));
        System.out.println("camera");
        WebElement mode=driver.findElement(By.xpath("//span[text()='Panorama']"));
        mode.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.navigate().back();
        System.out.println("Camera success");
    }
    public void browserClose(){
        driver.quit();
    }
    public static void main(String[] args)  {
        Advanced_xPath_Use adv = new Advanced_xPath_Use();
        adv.openBrowser();
        adv.openAmazon("https://www.amazon.in/");
        adv.searchProduct();
        adv.brands();
        adv.OSV();
        adv.displayResolution();
        adv.cameraModes();
        adv.browserClose();
    }
}
