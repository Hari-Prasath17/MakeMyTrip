package Step_Defenition;

import Page.ForgetPassoword;
import Page.LoginPage;
import Utility.Base_Class;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;

public class StepDefenition_LoginPage extends Base_Class {

    WebDriver driver=browserStart();
    LoginPage lp = new LoginPage(driver);
    ForgetPassoword fp = new ForgetPassoword(driver);

    @Given("User launches the browser")
    public void user_launches_the_browser() {
        System.out.println("Browser Initiated");
    }
    @Given("User navigates to OrangeHRM login page")
    public void user_navigates_to_orange_hrm_login_page() {
        openPage("https://opensource-demo.orangehrmlive.com/");
        System.out.println("Orange web application has been launched");
        setWaits(7);

    }
    @When("User enters correct username {string}")
    public void user_enters_correct_username(String name) {
        lp.userNameForLogin(name);
    }
    @When("User enters correct password {string}")
    public void user_enters_correct_password(String pass) {
        lp.passwordForLogin(pass);
    }
    @When("User enters login button")
    public void user_enters_login_button() {
        lp.loginOrange();
        setWaits(5);
    }
    @Then("User navigated towards home page")
    public void user_navigated_towards_home_page() throws IOException, InterruptedException {
          String home=driver.getTitle();
          String header="OrangeHRM";
        Assert.assertEquals(header,home);
        System.out.println(home);
        Thread.sleep(3000);
        screenShots("OrangeValidLogin");
        closeBrowser();
    }
    @When("User enters incorrect username {string}")
    public void user_enters_incorrect_username(String name) {
        lp.userNameForLogin(name);
    }
    @When("User enters incorrect password {string}")
    public void user_enters_incorrect_password(String pass) {
        lp.passwordForLogin(pass);
    }
    @Then("User must not navigated towards home page")
    public void user_must_not_navigated_towards_home_page() throws InterruptedException, IOException {
        String text = "Invalid credentials";
        Assert.assertEquals(text,lp.warningMessage());
        Thread.sleep(3000);
        screenShots("InvalidWarning");
        closeBrowser();
    }
    @Given("User clicks on forgot password")
    public void user_clicks_on_forgot_password() {
        fp.forgotPasswordLink();
        setWaits(5);
    }
    @Given("User displayed with Reset password pop-up")
    public void user_displayed_with_reset_password_pop_up() {
        System.out.println("User has been navigated to Reset password page");
    }
    @When("User enter the existing username {string}")
    public void user_enter_the_existing_username(String name) {
        fp.confirmNameBox(name);
    }
    @When("User clicks on Reset password button")
    public void user_clicks_on_reset_password_button() {
        fp.resetPassword();
        setWaits(5);
    }
    @Then("User displayed with confirmation pop-up")
    public void user_displayed_with_confirmation_pop_up() throws InterruptedException, IOException {
        String confirmation = driver.getTitle();
        System.out.println(confirmation);
        Thread.sleep(5000);
        screenShots("ResetPopup");
        closeBrowser();
    }


}
