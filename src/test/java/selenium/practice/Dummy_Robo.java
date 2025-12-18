package selenium.practice;

import Utility.Base_Class;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v136.page.model.WebAppManifest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

public class Dummy_Robo extends Base_Class {

    static WebDriver driver=browserStart();
    WebDriverWait wait;
    Robot ro;

    public void uploadFile() throws AWTException, InterruptedException {
        Thread.sleep(10000);
        WebElement pdf=driver.findElement(By.id("pickfiles"));
        pdf.click();
        Thread.sleep(10000);

        String filePath="C:\\Users\\user\\Downloads\\dummy-pdf_2.pdf";

        StringSelection ss = new StringSelection(filePath);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss,null);

        ro = new Robot();
        ro.keyPress(KeyEvent.VK_CONTROL);
        ro.keyPress(KeyEvent.VK_V);
        ro.keyRelease(KeyEvent.VK_V);
        ro.keyRelease(KeyEvent.VK_CONTROL);
        ro.keyPress(KeyEvent.VK_ENTER);
        ro.keyRelease(KeyEvent.VK_ENTER);
    }



    public static void main(String[] args) throws AWTException, InterruptedException {
        Dummy_Robo dr = new Dummy_Robo();
        openPage("https://www.ilovepdf.com/pdf_to_word");
        setWaits(5);
        dr.uploadFile();
        closeBrowser();
    }

}
