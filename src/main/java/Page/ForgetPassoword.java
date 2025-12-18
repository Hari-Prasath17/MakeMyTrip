package Page;

import Utility.Base_Class;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ForgetPassoword extends Base_Class {

    WebDriver driver;

    public ForgetPassoword(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    By forgotLink = By.xpath("//p[text()='Forgot your password? ']");
    By confirmName = By.name("username");
    By resetButton = By.xpath("//button[text()=' Reset Password ']");

    public void forgotPasswordLink(){
        WebElement forgot = driver.findElement(forgotLink);
        clickAction(forgot);
    }
    public void confirmNameBox(String name){
        WebElement uName = driver.findElement(confirmName);
        sendText(uName,name);
    }
    public void resetPassword(){
        WebElement reset = driver.findElement(resetButton);
        clickAction(reset);
    }
}
