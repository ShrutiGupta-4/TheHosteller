package base;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.util.Properties;

import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Base {
	public static void main(String[] args) throws Exception {
		Base base = new Base();
		System.out.println(base.getUrl());
		System.out.println(base.getFrameworkUrl());
		System.out.println(base.getBrowser());
	}
	
	private static WebDriver driver;
	public static WebDriver getDriver() {
		return driver;
	}
	public static void setDriver(WebDriver driver1) {
		driver=driver1;
	}
	
	public String getUrl() throws Exception{
		Properties prop=new Properties();
		prop.load(new FileInputStream
				("C:\\Users\\Shruti.4.Gupta\\eclipse-workspace\\TheHosteller\\src\\main\\java\\data.properties"));
		return prop.getProperty("url");
	}
	
	public String getFrameworkUrl() throws Exception{
			Properties prop=new Properties();
			prop.load(new FileInputStream
					("C:\\Users\\Shruti.4.Gupta\\eclipse-workspace\\TheHosteller\\src\\main\\java\\data.properties"));
			return prop.getProperty("frameworkUrl");
	}
	
	public String getBrowser() throws Exception{
		Properties prop=new Properties();
		prop.load(new FileInputStream
				("C:\\Users\\Shruti.4.Gupta\\eclipse-workspace\\TheHosteller\\src\\main\\java\\data.properties"));
		return prop.getProperty("browser");
	}
	
	public static void captureScreenshot(String name) {
		byte[] screenshot=((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.BYTES);
	Allure.addAttachment(name, new ByteArrayInputStream(screenshot));
	}
}
