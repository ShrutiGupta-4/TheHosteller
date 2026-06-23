package stepDefinations;

import org.testng.Assert;

import base.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pageObjects.A_HomePage;

public class A_HomepageSteps extends Base{
	A_HomePage home = new A_HomePage();
	@Given("user is on The Hosteller home page")
	public void user_is_on_the_hosteller_home_page() throws Exception{
	    getDriver().get(getUrl());
	    System.out.println("User is on Homepage");
	}
	@Then("home page is displayed successfully")
	public void home_page_is_displayed_successfully() {
		Assert.assertTrue(getDriver().findElement(home.logo).isDisplayed());
	    System.out.println("Homepage displayed successfully");
	}
}
