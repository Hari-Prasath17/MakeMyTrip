package selenium.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class DropDownDemo {

    WebDriver driver;
    Actions action;
    Select select;

    public void browserStart(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    public void openPage(String URL){
        driver.get(URL);
    }

    public void country(){
        WebElement countryBox=driver.findElement(By.xpath("//label[text()='Country']/parent::div/descendant::select"));
        select = new Select(countryBox);
        select.selectByValue("116");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        System.out.println("Country has been selected");
    }

    public void state(){
       WebElement stateBox= driver.findElement(By.xpath("//label[text()='State']/parent::span/descendant::select"));
       select = new Select(stateBox);
       select.selectByIndex(10);
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
       System.out.println("State has been selected");
    }

    public void city(){
        WebElement cityBox=driver.findElement(By.xpath("//span[text()='City']/parent::span//span[@class='selection']"));
        cityBox.click();
        WebElement search=driver.findElement(By.xpath("//input[@class='select2-search__field']"));
        search.sendKeys("Daytona Beach", Keys.ENTER);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        System.out.println("City has been selected");
    }

    public void zipcode(){
        WebElement codeBox=driver.findElement(By.xpath("//span[text()='Zip']/parent::span//span[@class='selection']"));
        codeBox.click();
        WebElement search2=driver.findElement(By.xpath("//input[@class='select2-search__field']"));
        search2.sendKeys("32118",Keys.ENTER);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        System.out.println("Code has been selected");
    }

    public void saveAndPreview(){
       WebElement saveButton=driver.findElement(By.id("xf-462≡xf-1270≡xf-1283≡xf-1288≡trigger≡≡c⊙4"));
       saveButton.click();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
       WebElement reviewButton=driver.findElement(By.id("xf-462≡xf-1270≡xf-1285≡trigger≡≡c⊙5"));
       reviewButton.click();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
       System.out.println("Details has been saved");
    }

    public void downloadPDF(){
        WebElement PDF=driver.findElement(By.id("xf-462≡xf-1278≡xf-1293≡trigger≡≡c⊙2"));
        PDF.click();
        System.out.println("PDF has been downloaded");
    }

    public void closeBrowser(){
        driver.quit();
    }

    public static void main(String[] args) {
        DropDownDemo dd = new DropDownDemo();
        dd.browserStart();
        dd.openPage("https://demo.orbeon.com/demo/fr/orbeon-features/dependent-dropdowns/new?form-version=1");
        dd.country();
        dd.state();
        dd.city();
        dd.zipcode();
        dd.saveAndPreview();
        dd.downloadPDF();
        dd.closeBrowser();
    }
}
