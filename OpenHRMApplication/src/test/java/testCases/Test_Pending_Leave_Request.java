package testCases;

import static org.testng.Assert.assertEquals;

import org.apache.log4j.Logger;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import commonFunctions.CommonFunctions;
import pageObjects.Dashboard_Page_Objects;
import pageObjects.Login_Page_Objects;

public class Test_Pending_Leave_Request extends CommonFunctions {

	String actualMessage = null;
	static Logger logger=Logger.getLogger(Test_Pending_Leave_Request.class);

	public void login() {

		logger.info("Logging in to the Orange HRM Application ");
		PageFactory.initElements(driver, Login_Page_Objects.class);
		Login_Page_Objects.userName.sendKeys(properties.getProperty("username"));
		Login_Page_Objects.password.sendKeys(properties.getProperty("password"));
		Login_Page_Objects.submitButton.click();

	}

	public void getPendingLeaveRequests() {
		PageFactory.initElements(driver, Dashboard_Page_Objects.class);
		actualMessage = Dashboard_Page_Objects.pendingLeaveRequests.getText();

	}

	@Test
	public void verifyPendingLeaveRequests() {

		login();
		logger.info("Getting the Pending Leave Requests Details ");
		getPendingLeaveRequests();
		assertEquals(actualMessage, "01. Manali Kulkarni 2021-04-20");
		logger.info("End of Test_Pending_Leave_Request test case ");
	}

}
