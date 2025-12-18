package Page;

import Utility.Base_Class;
import org.openqa.selenium.By;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends Base_Class {

    //WebDriver driver;
    //TakesScreenshot ts;
    public LoginPage(WebDriver driver){
        Base_Class.driver=driver;
        PageFactory.initElements(driver,this);
    }

    By uName = By.name("username");
    By pWord = By.name("password");
    By logButton = By.xpath("//button[text()=' Login ']");
    By warning = By.xpath("//p[text()='Invalid credentials']");

    public void userNameForLogin(String name){
        WebElement userName=driver.findElement(uName);
        sendText(userName,name);
    }
    public void passwordForLogin(String pass){
        WebElement passWord=driver.findElement(pWord);
        sendText(passWord,pass);
    }
    public void loginOrange(){
        WebElement logins=driver.findElement(logButton);
        clickAction(logins);
    }
    public String warningMessage(){
        WebElement warningText = driver.findElement(warning);
        return warningText.getText();
    }
}
