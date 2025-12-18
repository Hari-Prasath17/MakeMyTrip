package selenium.practice;

import Utility.Base_Class;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.io.IOException;

public class Js_Execution extends Base_Class {
   static WebDriver driver = browserStart();
   JavascriptExecutor js;
   TakesScreenshot ts;

   public void jsSteps(String fileName) throws InterruptedException, IOException {
       js = (JavascriptExecutor) driver;
       ts = (TakesScreenshot) driver;

       WebElement nameBox=driver.findElement(By.xpath("//input[@id='name']"));
       js.executeScript("arguments[0].value='Vignesh'",nameBox);
       Thread.sleep(5000);

       File src=ts.getScreenshotAs(OutputType.FILE);
       File des = new File("target/Outputs"+fileName+".png");
       FileUtils.copyFile(src,des);
   }

    public static void main(String[] args) throws InterruptedException, IOException {
        Js_Execution jse = new Js_Execution();
        openPage("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        windowManagement();
        setWaits(5);
        jse.jsSteps("Page1");
        //closeBrowser();
    }
}
