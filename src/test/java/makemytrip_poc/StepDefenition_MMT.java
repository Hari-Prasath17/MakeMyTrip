package makemytrip_poc;

import Page.MMT_Logins;
import Utility.Base_Class;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebElement;

import java.io.IOException;

public class StepDefenition_MMT extends Base_Class {

    MMT_Logins mmt = new MMT_Logins(driver);

    @Given("User navigated towards Make My Trip page")
    public void user_navigated_towards_make_my_trip_page() {
       openPage("https://www.makemytrip.com/");
       setWaits(5);
       System.out.println("Make My Trip page has been launched");
    }
    @When("User closes the Pop up")
    public void user_closes_the_pop_up() {
         mmt.closePopUp();
         setWaits(5);
    }
    @Then("User displayed with home page")
    public void user_displayed_with_home_page() throws IOException {
        mmt.confirmationText();
        System.out.println("Make My trip page Home Screen is Visible");
        screenShots("HomeMMT");
    }
    @When("User clicks on Bus Tab")
    public void user_clicks_on_bus_tab() {
        mmt.busesTab();
        System.out.println("Make My Trip displays bus ticket booking");
        setWaits(5);
    }
    @Then("User clicks the From box")
    public void user_clicks_the_from_box() {
        mmt.startPoint();
        setWaits(3);
        System.out.println("User clicked from text box");
    }
    @Then("User selects the departure location")
    public void user_selects_the_departure_location()  {
        mmt.departure();
        System.out.println("User has selected their departure location");
        setWaits(5);
    }
    @Then("User selects the arrival location")
    public void user_selects_the_arrival_location() {
        mmt.arrival();
        System.out.println("User has selected the arrival location");
        setWaits(3);
    }
    @Then("User selects the travel date")
    public void user_selects_the_travel_date_as() {
        mmt.selectedDate();
        System.out.println("User has selected their travel date");
        setWaits(3);
    }
    @Then("User clicks on search button")
    public void user_clicks_on_search_button() {
         mmt.clickSearchButton();
         System.out.println("User has clicked on search button");
         setWaits(5);
    }
    @Then("User selects filters as AC and Sleeper")
    public void user_selects_filters_as_ac_and_sleeper() {
        mmt.clickAC_AndSleeper();
        System.out.println("User has selected AC and Sleeper as Interest");
        setWaits(2);
    }
    @Then("User clicks on single checkbox")
    public void user_clicks_on_single_checkbox() {
        mmt.clickSeatSelection();
        System.out.println("User has opted single seat");
        setWaits(3);
    }
    @Then("User selects the Pick up Location")
    public void user_selects_the_pick_up_location() {
        mmt.clickPickUpPoint();
        System.out.println("User has selected the Pick up location");
    }
    @Then("User selects the Pick up time")
    public void user_selects_the_pick_up_time() {
        mmt.clickPickUpTime();
        System.out.println("User has selected the pick up time");
    }
    @Then("User selects the travels")
    public void user_selects_the_travels() {
        mmt.selectOperators();
        System.out.println("User has selected their choice of two operators");
    }
    @Then("User selects the drop point")
    public void user_selects_the_drop_point() {
        mmt.passengerDropPoint();
        System.out.println("User has selected their drop point location");
        setWaits(5);
    }
    @Then("User selects the drop time")
    public void user_selects_the_drop_time() {
        mmt.clickDropTime();
        System.out.println("User has selected the drop time");
        setWaits(5);
    }
    @Then("User checks the ticket price amounts")
    public void user_checks_the_ticket_price_amounts() {
        mmt.getBusTickestPrice();
        System.out.println("Above are the prices of selected travels");
    }
    @Then("User Selects the cheap price and select seats")
    public void user_selects_the_cheap_price_and_select_seats() {
        mmt.clickTheCheapPrice();
        System.out.println("User has selected the seat of low cost");
    }
    @Then("User selects the boarding area")
    public void user_selects_the_boarding_area() {
        mmt.boardingLocation();
        System.out.println("User has selected the boarding place");
    }
    @Then("User selects the destination area")
    public void user_selects_the_destination_area() {
        mmt.destinedLocation();
        System.out.println("User has selected the final stop location");
    }
    @Then("User clicks on continue")
    public void user_clicks_on_continue() {
        mmt.clickContinueButton();
        System.out.println("User has opted to continue with selected locations");
        setWaits(5);
    }
    @Then("User enters travellers details")
    public void user_enters_travellers_details() {
        mmt.travellerDetails();
        System.out.println("User selected the traveller details");
    }
    @Then("User enters travellers contact details")
    public void user_enters_travellers_contact_details() {
        mmt.contactDetails();
        System.out.println("User entered the traveller contact details");
    }
    @Then("User selects the their state")
    public void user_selects_the_their_state() {
        mmt.selectHomeState();
        mmt.clickState();
        System.out.println("User selected their state");
        setWaits(5);
    }
    @Then("User clicks on confirm check box")
    public void user_clicks_on_confirm_check_box() throws InterruptedException {
       mmt.clickConfirmCheckBox();
       System.out.println("User has clicked the confirm and saving bills check box");
       Thread.sleep(5000);
    }
    @Then("User clicks on Continue button")
    public void user_clicks_on_continue_button() {
       mmt.continueButtonClick();
       System.out.println("User has clicked the continue button for payments");
       setWaits(20);
    }
    @Then("User confirms the navigation towards payment page")
    public void user_confirms_the_navigation_towards_payment_page() throws IOException, InterruptedException {
        mmt.confirmTextPayment();
        Thread.sleep(3000);
        screenShots("Make My Trip Payment page");
    }



}
