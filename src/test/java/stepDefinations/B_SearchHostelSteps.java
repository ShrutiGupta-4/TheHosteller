package stepDefinations;

import java.lang.Thread;
import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.Base;
import base.Base.*;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.SearchPage;

import org.apache.logging.log4j.*;

public class B_SearchHostelSteps extends Base{
	private static final Logger log = LogManager.getLogger(B_SearchHostelSteps.class);
	private SearchPage search;
	private WebDriverWait wait;
	public void initializeObjects() {
		search = new SearchPage(getDriver());
		wait = new WebDriverWait(getDriver(),Duration.ofSeconds(10));
	}
	
	@When("user selects destination {string}")
	public void user_selects_destination(String city) {
		initializeObjects();
	    try {
	    	wait.until(ExpectedConditions.elementToBeClickable(search.getClosePopup()));
	    	search.closePopup();
	    	captureScreenshot("Popup Closed");
	    	wait.until(ExpectedConditions.visibilityOf(search.getSearchBox()));
	    	search.getSearchBox().sendKeys(city);
	    	search.getSearchBox().sendKeys(Keys.ENTER);
	    	wait.until(ExpectedConditions.elementToBeClickable(search.getCheckInInput()));
	    	captureScreenshot("Delhi Selected");
	    	log.info("Delhi selected");
	    }
	    catch(Exception e){
	    	log.error("Failed while selecting destination",e);
	    	throw new RuntimeException(e);
	    }
	}
	@When("user selects check in date")
	public void user_selects_check_in_date() {
	    try {
	    	wait.until(ExpectedConditions.elementToBeClickable(search.getCheckInInput()));
	    	search.openCalendar();
	    	captureScreenshot("Calendar Opened");
	    	wait.until(ExpectedConditions.elementToBeClickable(search.getCheckInDate()));
	    	search.selectCheckInDate();
	    	captureScreenshot("Check In selected");
	    	log.info("Check In selected");
	    }
	    catch(Exception e) {
	    	log.error("Check In Failed", e);
	    	throw new RuntimeException(e);
	    }
	}
	@When("user selects check out date")
	public void user_selects_check_out_date() {
	    try {
	    	wait.until(ExpectedConditions.elementToBeClickable(search.getCheckOutDate()));
	    	search.selectCheckOutDate();
	    	captureScreenshot("Check Out selected");
	    	log.info("Check out selected");
	    }
	    catch(Exception e) {
	    	log.error("Check In Failed", e);
	    	throw new RuntimeException(e);
	    }
	}
	@When("user clicks Book Now")
	public void user_clicks_book_now() {
		try {
	    	wait.until(ExpectedConditions.elementToBeClickable(search.getBookNowBtn()));
	    	search.clickBookNow();
	    	captureScreenshot("Book Now Clicked");
	    	log.info("Book Now Clicked");
	    	wait.until(ExpectedConditions.visibilityOf(search.getHostelResult()));
	    }
	    catch(Exception e) {
	    	log.error("Book Now Failed", e);
	    	throw new RuntimeException(e);
	    }
	}
	
	@Then("hostel search results are displayed")
	public void hostel_search_results_are_displayed() {
		initializeObjects();
		try {
			wait.until(ExpectedConditions.visibilityOf(search.getHostelResult()));
			captureScreenshot("Search Results");
	    	log.info("Search Results Displayed");
	    	Assert.assertTrue(search.getHostelResult().isDisplayed());
		}
		catch(Exception e) {
	    	log.error("Search Result Validation Failed", e);
	    	throw new RuntimeException(e);
	    }
	}
}
