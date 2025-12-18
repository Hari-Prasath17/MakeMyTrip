package selenium.practice;

import Utility.Base_Class;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

public class Robot_Class extends Base_Class {
    static WebDriver driver= browserStart();
    WebDriverWait wait;
    Robot robot;

    public void fileUpload() throws InterruptedException, AWTException {
        wait= new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement PDF=driver.findElement(By.id("pickfiles"));

        String filePath="C:\\Users\\user\\Downloads\\dummy-pdf_2.pdf";

        WebElement button=wait.until(ExpectedConditions.elementToBeClickable(PDF));
        button.click();
        Thread.sleep(2000);

        StringSelection ss = new StringSelection(filePath);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss,null);

        robot = new Robot();
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        String expect="PDF to WORD | Convert PDF to Word online for free";
        String actual= driver.getTitle();
        System.out.println(actual);
        if (expect.equals(actual)){
            System.out.println("File Uploaded");
        }else {
            System.out.println("File upload failed");
        }
    }

    public static void main(String[] args) throws InterruptedException, AWTException {
        Robot_Class rc = new Robot_Class();
        openPage("https://www.ilovepdf.com/pdf_to_word");
        windowManagement();
        rc.fileUpload();
        closeBrowser();
    }
}
