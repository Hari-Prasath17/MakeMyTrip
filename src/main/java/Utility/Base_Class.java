package Utility;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class Base_Class {

    public static WebDriver driver;
    public static WebDriverWait wait;
    TakesScreenshot ts;
    static Select select;
    static JavascriptExecutor js;

    public static WebDriver browserStart(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        return driver;
    }
    public static void globalWait(WebDriver dr){
        driver = dr;
        wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    }
    public WebElement waitForVisibility(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public WebElement waitForClick(By locator){
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    public void click(By locator){
        waitForClick(locator).click();
    }
    public void type(By locator,String text){
        waitForVisibility(locator).sendKeys(text);
    }
    public WebElement waitForPresence(By locator){
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    public void waitForInvisibility(By locator){
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
    public static void openPage(String URL){
        driver.get(URL);
    }
    public static void windowManagement(){
        driver.manage().window().maximize();
    }
    public static void closeTab(){
        driver.close();
    }
    public static void closeBrowser(){
        driver.quit();
    }
    public static void setWaits(long time){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
    }
    public static void sendText(WebElement element,String keys){
        element.sendKeys(keys);
    }
    public static void clickAction(WebElement element){
        element.click();
    }
    public void screenShots(String fileName) throws IOException {
        ts=(TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File des = new File("target/test-classes"+fileName+".png");
        FileUtils.copyFile(src,des);
    }
    public static void selectByVisibleText(WebElement element,String text){
        select = new Select(element);
        select.selectByVisibleText(text);
    }
    public static void jsMethod(WebElement element){
        js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click()",element);
    }
}
