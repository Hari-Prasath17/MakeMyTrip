package selenium.practice;

import Utility.Base_Class;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class WindowsHandling extends Base_Class {
       static WebDriver driver = browserStart();

       public void switchWindow(){
           WebElement searchBox=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
           searchBox.sendKeys("mobiles", Keys.ENTER);
           setWaits(3);
           WebElement brand=driver.findElement(By.xpath("//span[text()='Motorola']"));
           brand.click();
           setWaits(5);
           WebElement firstModel=driver.findElement(By.xpath
                   ("//h2[text()='Results']/ancestor::span[@data-component-type='s-search-results']" +
                   "//div[@class='puisg-col-inner']//div[@data-cy='title-recipe'][1]"));
           firstModel.click();
           setWaits(5);

           Set<String> allWindows=driver.getWindowHandles();
           String oldWindow=driver.getWindowHandle();
           List<String> li = new ArrayList<>();

           for (String latest:allWindows){
               li.add(latest);
               if (!latest.equals(oldWindow)){
                   driver.switchTo().window(latest);
               }
           }
           WebElement buyButton=driver.findElement(By.xpath("//input[@id='buy-now-button']"));
           clickAction(buyButton);
       }
    public static void main(String[] args) {
        WindowsHandling wh = new WindowsHandling();
        openPage("https://www.amazon.in/");
        windowManagement();
        setWaits(5);
        wh.switchWindow();
        closeBrowser();
    }
}
