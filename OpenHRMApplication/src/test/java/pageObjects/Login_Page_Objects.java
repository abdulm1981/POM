package pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login_Page_Objects {
	
	@FindBy(name = "username")
	public static WebElement userName;
	
	@FindBy(name = "password")
	public static WebElement password;
	
	@FindBy(xpath  = "//button[normalize-space()='Login']")
	public static WebElement submitButton;
	
	

}
