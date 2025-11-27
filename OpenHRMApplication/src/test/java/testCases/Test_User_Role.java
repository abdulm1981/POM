
package testCases;

import static org.testng.Assert.assertEquals;

import org.apache.log4j.Logger;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import commonFunctions.CommonFunctions;
import pageObjects.Login_Page_Objects;
import pageObjects.USer_Role_Page_Objects;

public class Test_User_Role extends CommonFunctions {

	static Logger logger=Logger.getLogger(Test_User_Role.class);
	
	public void moveToUsersPage() {

		Actions actions = new Actions(driver);
		actions.moveToElement(USer_Role_Page_Objects.adminLink);
		actions.moveToElement(USer_Role_Page_Objects.userManagementLink);
		actions.moveToElement(USer_Role_Page_Objects.UsersLink);
		actions.click().build().perform();

	}

	public void selectUserRole() {

		Select selectRole = new Select(USer_Role_Page_Objects.userRole);
		selectRole.selectByIndex(1);

	}

	public void selectUserStatus() {

		Select selectStatus = new Select(USer_Role_Page_Objects.userStatus);
		selectStatus.selectByIndex(1);

	}

	@Test
	public void checkUserRole() {
		
		/*
		 * PageFactory.initElements(driver, Login_Page_Objects.class);
		 * Login_Page_Objects.userName.sendKeys(properties.getProperty("username"));
		 * Login_Page_Objects.password.sendKeys(properties.getProperty("password"));
		 * Login_Page_Objects.submitButton.click();
		 */
		
		PageFactory.initElements(driver, USer_Role_Page_Objects.class);
		logger.info("Navigating to Users Page");
		moveToUsersPage();
		logger.info("Selcting the Users Role");
		selectUserRole();
		logger.info("Selcting the Users Status");
		selectUserStatus();
		USer_Role_Page_Objects.searchButton.click();
		String actualRoleValue = USer_Role_Page_Objects.userRoleValue.getText();
		String actualStatusValue = USer_Role_Page_Objects.userStatusValue.getText();

		logger.info("Verifying the results");
		Assert.assertEquals(actualRoleValue, "Admin");
		Assert.assertEquals(actualStatusValue, "Enabled");
		logger.info("End of Test_User_Role test case");

	}

}
