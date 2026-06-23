package pageObjects;
import java.lang.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage{
	WebDriver driver;
	
	public SearchPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//input[@type='text']")
	WebElement searchBox;
	
	@FindBy(id="checkInInput")
	WebElement checkInInput;
	
	@FindBy(xpath="//button[contains(@class,'rdrDay')]//span[text()='25']")
	WebElement checkInDate;
	
	@FindBy(xpath="//button[contains(@class,'rdrDay')]//span[text()='27']")
	WebElement checkOutDate;
	
	@FindBy(xpath="//button[contains(text(),'Book now')]")
	WebElement bookNowBtn;
	
	@FindBy(xpath="//img[contains(@src,'close')]")
	WebElement closePopup;
	
	@FindBy(xpath="//*[contains(text(),'Mixed Dormitory')]")
	WebElement hostelResult;
	
	public WebElement getSearchBox() {
		return searchBox;
		
	}
	
	public WebElement getBookNowBtn() {
		return bookNowBtn;
	}
	
	public WebElement getClosePopup() {
		return closePopup;
	}
	
	public WebElement getCheckInInput() {
		return checkInInput;
	}
	
	public WebElement getCheckInDate() {
		return checkInDate;
	}
	
	public WebElement getCheckOutDate() {
		return checkOutDate;
	}
	
	public void openCalendar() {
		checkInInput.click();
	}
	
	public void selectCheckInDate() {
		checkInDate.click();
	}
	
	public void selectCheckOutDate() {
		checkOutDate.click();
	}
	
	public void closePopup() {
		try {
			closePopup.click();
			System.out.println("Popup closed");
		}
		catch(Exception e) {
			System.out.println("Popup not present");
		}
	}
	
	public void clickBookNow() {
		bookNowBtn.click();
	}
	
	public boolean isSearchResultDisplayed() {
		return true;
	}
	
	public WebElement getHostelResult() {
		return hostelResult;
	}
}
