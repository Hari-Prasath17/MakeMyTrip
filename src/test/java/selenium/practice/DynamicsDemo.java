package selenium.practice;

import Utility.Base_Class;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;
import java.util.Set;

public class DynamicsDemo extends Base_Class {

    static WebDriver driver = browserStart();
    Actions action;
    public void phonePurchase() {

        action = new Actions(driver);

        WebElement searchBox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
        searchBox.sendKeys("mobiles", Keys.ENTER);
        setWaits(3);

        WebElement brand = driver.findElement(By.xpath("//span[text()='Motorola']"));
        brand.click();
        setWaits(10);

        List<WebElement> models = driver.findElements(By.xpath
                ("//h2[text()='Results']/ancestor::span[@data-component-type='s-search-results']" +
                        "//div[@class='puisg-col-inner']//div[@data-cy='title-recipe'][1]"));
        System.out.println("Total no of phones: "+models.size());

        for (int i = 0; i<models.size() ; i++) {
            WebElement phone=models.get(i);
            action.moveToElement(phone).click().perform();
            System.out.println("Phone"+(i+1)+"Has been selected");
            setWaits(5);

            Set<String> allWindows=driver.getWindowHandles();
            System.out.println("Window Handles here: "+allWindows);

            String oldWindow= driver.getWindowHandle();
            System.out.println("First windows here is: "+oldWindow);

            for (String latest: allWindows){
                if (!latest.equals(oldWindow)){
                    driver.switchTo().window(latest);
                    System.out.println("Window has been shifted");
                    setWaits(3);
                    closeTab();
                    System.out.println("Recent new window has been closed");
                    driver.switchTo().window(oldWindow);
                    System.out.println("Back to the starting window");
                    setWaits(5);
                }
            }
            System.out.println("-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");
        }
    }
        public static void main (String[]args){
            DynamicsDemo dd = new DynamicsDemo();
            openPage("https://www.amazon.in/");
            windowManagement();
            setWaits(5);
            dd.phonePurchase();
            closeBrowser();
        }
    }
