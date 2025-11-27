package pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class USer_Role_Page_Objects {
	//searchBtn
	
	@FindBy(id = "menu_admin_viewSystemUsers")
	public static WebElement userName;
	@FindBy(id = "searchSystemUser_userType")
	public static WebElement userRole;
	@FindBy(id = "searchSystemUser_status")
	public static WebElement userStatus;
	@FindBy(id = "searchBtn")
	public static WebElement searchButton;
	@FindBy(xpath  = "//tr/td[3]")
	public static WebElement userRoleValue;
	@FindBy(xpath  = "//tr/td[5]")
	public static WebElement userStatusValue;
	@FindBy(linkText ="Admin")
	public static WebElement adminLink;
	@FindBy(xpath  ="//span[normalize-space()='User Management']")
	public static WebElement userManagementLink;
	@FindBy(xpath  ="//a[normalize-space()='Users']")
	public static WebElement UsersLink;
	
	
	
	
	
	
	
}
