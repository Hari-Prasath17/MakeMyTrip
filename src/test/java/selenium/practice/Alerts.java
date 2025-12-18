package selenium.practice;

import Utility.Base_Class;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Alerts extends Base_Class {

    WebDriver driver = browserStart();
    Alert alert;

    public void popUps(){
        setWaits(3);
        WebElement alertBox=driver.findElement(By.xpath("//button[@name='alertbox']"));
        alertBox.click();
        setWaits(2);
        alert=driver.switchTo().alert();
        alert.accept();

        WebElement confirmAlertBox=driver.findElement(By.xpath("//button[@name='confirmalertbox']"));
        confirmAlertBox.click();
        setWaits(2);
        alert.dismiss();

        WebElement promptAlertBox=driver.findElement(By.xpath("//button[@name='promptalertbox1234']"));
        promptAlertBox.click();
        setWaits(2);
        alert.sendKeys("Yes");
        alert.accept();
        setWaits(2);
        System.out.println("Alert Handling done");
    }
    public static void main(String[] args) {
        Alerts al = new Alerts();
        //browserStart();
        openPage("https://vinothqaacademy.com/alert-and-popup/");
        al.popUps();
        closeBrowser();
    }
}
