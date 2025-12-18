package selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Search_Product {

    public void setBrowser() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();
        WebElement searchBox=driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']"));
        searchBox.sendKeys("Dumbells", Keys.ENTER);
        Thread.sleep(3000);
        driver.close();
    }

    public static void main(String[] args) throws InterruptedException {
    Search_Product sp = new Search_Product();
     sp.setBrowser();
    }
}
