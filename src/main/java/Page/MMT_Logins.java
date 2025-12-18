package Page;

import Utility.Base_Class;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MMT_Logins extends Base_Class {

    public MMT_Logins(WebDriver driver){
        Base_Class.driver=driver;
        PageFactory.initElements(driver,this);
    }

    By close = By.xpath("//span[@class='commonModal__close']");
    By bus = By.className("menu_Buses");
    By fromClick = By.xpath("//span[text()='From']");
    By fromBox = By.xpath("//p[text()='POPULAR CITIES']" +
            "/parent::div/following-sibling::ul//span[text()='Chennai, Tamil Nadu']");
    //By toClick = By.xpath("//span[text()='From']");
    By toBox = By.xpath("//p[text()='POPULAR CITIES']" +
            "/parent::div/following-sibling::ul//span[text()='Bangalore, Karnataka']");
    //By calender = By.xpath("//input[@id='travelDate']");
    By dateSelect = By.xpath("//div[text()='December 2025']" +
            "/parent::div/following-sibling::div//div[text()='20']");
    By searchButton = By .xpath("//button[@id='search_button']");
    By acIcon = By.xpath("//span[@class='acIcon appendRight5']");
    By sleeperButton = By.xpath("//span[@class='sleeperIcon appendRight5']");
    By seatCheckBox = By.xpath("//div[text()='Single Seats']");
    By pickUpPoint = By.xpath("//span[text()='Pick up point - Chennai, Tamil Nadu']" +
            "/parent::div/following-sibling::div//input[@class='Checkbox_searchInputArea__m3aQu']");
    By locationName = By.xpath("//p[text()='Sholinganallur']");
    By pickupTime = By.xpath("//span[text()='Pick up time - Chennai, Tamil Nadu']" +
            "/parent::div/following-sibling::div//span[@class='moonIcon appendRight5']");
    By busOperators = By.xpath("//span[text()='Operators']" +
            "/parent::div/following-sibling::div//input[@class='Checkbox_searchInputArea__m3aQu']");
    By operator1 = By.xpath("//div[@class='appendBottom16']" +
            "/parent::div/following-sibling::div//p[text()='IntrCity SmartBus']");
    By operator2 = By.xpath("//div[@class='appendBottom16']" +
            "/parent::div/following-sibling::div//p[text()='PARVEEN TRAVELS']");
    By dropPoint = By.xpath("//span[text()='Drop point - Bangalore, Karnataka']" +
            "/parent::div/following-sibling::div//input[@class='Checkbox_searchInputArea__m3aQu']");
    By dropLocation = By.xpath("//p[text()='Lalbagh']");
    By dropTime = By.xpath("//span[text()='Drop time - Bangalore, Karnataka']" +
            "/parent::div/following-sibling::div//span[@class='sunrise appendRight5']");
    By busFairs = By.xpath("//div[@class='BusCard_rightPriceSection__N4ANv']");
    By selectSeats = By.xpath("//button[text()='Select Seats']");
    By seatsAvailable = By.xpath("//div[@class='SeatMapContainer_font10__sDtwv false']");
    By boardingPoint = By.xpath("//div[text()='Sholinganallur']/parent::div");
    By destinedPoint = By.xpath("//div[text()='Lalbagh']/parent::div");
    By continueButton = By.xpath("//button[text()='Continue']");
    By nameBox = By.xpath("//input[@id='fname']");
    By ageBox = By.xpath("//input[@id='age']");
    By genderBox = By.xpath("//div[@class='maleTab ']");
    By emailBox = By.xpath("//input[@name='email id']");
    By phoneBox = By.xpath("//input[@id='mobileNumber']");
    By stateDropDown = By.xpath("//input[@id='dt_state_gst_info']");
    By choosenState = By.xpath("//h2[text()='Your pincode and state']/parent::div/following-sibling::div//li[text()='Puducherry']");
    By confirmBox = By.xpath("//span[@class='checkboxWpr']");
    By continueButton2 = By.xpath("//span[text()='Continue']");
    By paymentOptions = By.xpath("//h2[text()='Payment Options']");

    JavascriptExecutor js;
    Actions action;

    public void closePopUp(){
        WebElement closeButton=driver.findElement(close);
        clickAction(closeButton);
    }
    public void confirmationText(){
       String confirmation=driver.getTitle();
        System.out.println(confirmation);
    }
    public void busesTab(){
        WebElement buses=driver.findElement(bus);
        clickAction(buses);
    }
    public void startPoint(){
        WebElement starting=driver.findElement(fromClick);
        clickAction(starting);
    }
    public void departure(){
        WebElement from=driver.findElement(fromBox);
        clickAction(from);
    }
    public void arrival(){
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement stop=wait.until(ExpectedConditions.visibilityOfElementLocated(toBox));
        clickAction(stop);
    }
    public void selectedDate(){
        WebElement chosenDate=driver.findElement(dateSelect);
        clickAction(chosenDate);
    }
    public void clickSearchButton(){
        WebElement search=driver.findElement(searchButton);
        clickAction(search);
    }
    public void clickAC_AndSleeper(){
        WebElement ac=driver.findElement(acIcon);
        clickAction(ac);
        WebElement sleeper=driver.findElement(sleeperButton);
        clickAction(sleeper);
    }
    public void clickSeatSelection(){
        WebElement singleSeat=driver.findElement(seatCheckBox);
        clickAction(singleSeat);
    }
    public void clickPickUpPoint(){
        WebElement pick=driver.findElement(pickUpPoint);
        pick.sendKeys("Sholinganallur");
        WebElement area=driver.findElement(locationName);
        clickAction(area);
    }
    public void clickPickUpTime(){
        WebElement startTime=driver.findElement(pickupTime);
        clickAction(startTime);
    }
    public void selectOperators(){
        WebElement buses=driver.findElement(busOperators);
        buses.sendKeys("IntrCity SmartBus");
        WebElement travels1=driver.findElement(operator1);
        clickAction(travels1);
        buses.clear();
        buses.sendKeys("PARVEEN TRAVELS");
        WebElement travels2=driver.findElement(operator2);
        clickAction(travels2);
    }
    public void passengerDropPoint(){
       WebElement dropPlace = driver.findElement(dropPoint);
       dropPlace.sendKeys("Lalbagh");
       WebElement drop=driver.findElement(dropLocation);
       clickAction(drop);
    }
    public void clickDropTime() {
        WebElement endTime=driver.findElement(dropTime);
        clickAction(endTime);
    }
    public void getBusTickestPrice() {
       List<WebElement> ticketPrices=driver.findElements(busFairs);
       for (WebElement prices:ticketPrices){
           System.out.print(prices.getText());
           System.out.println();
       }
    }
    public void clickTheCheapPrice() {
        List<WebElement> ticketPrices=driver.findElements(busFairs);
        int low = Integer.MAX_VALUE;
        WebElement lowPrice = null;

        for (WebElement price:ticketPrices){
            String text=price.getText().replaceAll("[^0-9]","");
            if (!text.isEmpty()){
                int value=Integer.parseInt(text);
                if (value<low) {
                    low=value;
                    lowPrice=price;
                }
            }
        }
        System.out.println("Cheaper ticket is: "+low);
        lowPrice.findElement(selectSeats).click();

        List<WebElement> seats=driver.findElements(seatsAvailable);
        int cheaper=Integer.MAX_VALUE;
        WebElement cheapest=null;
        for (WebElement seat:seats) {
            String nos=seat.getText().replaceAll("[^0-9]","");
            if (!nos.isEmpty()){
                int count=Integer.parseInt(nos);
                if (count<cheaper) {
                    cheaper=count;
                    cheapest=seat;
                }
            }
        }
        System.out.println("Selected seat is: "+cheaper);
        clickAction(cheapest);
    }
    public void boardingLocation(){
        WebElement board=driver.findElement(boardingPoint);
        clickAction(board);
    }
    public void destinedLocation(){
        WebElement destine=driver.findElement(destinedPoint);
        clickAction(destine);
    }
    public void clickContinueButton(){
       WebElement cont=driver.findElement(continueButton);
       clickAction(cont);
    }
    public void travellerDetails(){
        WebElement travellerName=driver.findElement(nameBox);
        travellerName.sendKeys("Vignesh");
        WebElement travellerAge=driver.findElement(ageBox);
        travellerAge.sendKeys("33");
        WebElement travellerGender=driver.findElement(genderBox);
        clickAction(travellerGender);
    }
    public void contactDetails(){
        WebElement email=driver.findElement(emailBox);
        email.sendKeys("test@gmail.com");
        WebElement phone=driver.findElement(phoneBox);
        phone.sendKeys("9997774422");
    }
    public void selectHomeState(){
        WebElement homeState=driver.findElement(stateDropDown);
        clickAction(homeState);
    }
    public void clickState(){
        WebElement state=driver.findElement(choosenState);
        clickAction(state);
    }
    public void clickConfirmCheckBox(){
        WebElement confirms=driver.findElement(confirmBox);
        clickAction(confirms);
    }
    public void continueButtonClick(){
       WebElement continue2=driver.findElement(continueButton2);
       clickAction(continue2);
    }
    public void confirmTextPayment(){
        WebElement paymentModes=driver.findElement(paymentOptions);
        String textValue=paymentModes.getText();
        System.out.println(textValue);
    }

}
