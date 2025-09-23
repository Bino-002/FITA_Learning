package automation.Test_case.smoke_test;
import java.time.Duration;

//selenium import 
import org.openqa.selenium.WebDriver;
//import testng
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import automation.drivers.webDriver;
//import pages 
import automation.pages.homepage;
import automation.pages.create_an_account_page.create_an_account;
import automation.pages.loginpage.loginpage;
public class smoke_test extends webDriver {
static WebDriver driver;

@BeforeTest
public static void initialize () {
	driver= webDriver.setup();
}


@Test(priority=1)
public static void tc_01_verify_loginuser_with_correct_email_and_password(){
	
	loginpage.enter_email(driver, "binofita@gmail.com");
	loginpage.enter_password(driver, "1234");
	loginpage.click_loginwithpassword(driver);
	homepage.verify_signout(driver);
	
	
}

@Test(priority=2)
public static void tc_02_Verify_login_with_incorrect_email() {
	loginpage.enter_email(driver, "binofita12as@gmail.com");
	loginpage.enter_password(driver, "1234");
	loginpage.click_loginwithpassword(driver);
	loginpage.enter_incorrect_email(driver, "Email does not exist with Database","Expected Alert text","Element present");

}

@Test(priority=3)
public static void tc_03_verify_login_with_wrong_password() {
	loginpage.enter_email(driver, "binofita@gmail.com");
	loginpage.enter_password(driver, "121212");
	loginpage.click_loginwithpassword(driver);
	loginpage.enter_incorrect_password(driver,"Email or Password is incorrect","Expected Alert text","Element present" );
   
}
@Test(priority=4)
public static void tc_04_verify_Management_tool_text_in_login_page() {
	
	loginpage.verify_management_text(driver,"Management Tool","Expected Alert text");
}

@Test(priority=5)
public static void tc_08_verify_home_page_elements () {
	loginpage.enter_email(driver, "binofita@gmail.com");
	loginpage.enter_password(driver, "1234");
	loginpage.click_loginwithpassword(driver);
	homepage.verify_newuser(driver, "New User", "matching test for new user");
	homepage.verify_onboarduser(driver, "Onboarding", "matching test for onboarding");
	homepage.verify_existinguser(driver, "Existing User/Employee", "matching test for existing user");
	homepage.verify_signout(driver);
}

@Test(priority=6)
public static void tc_05_Verify_creating_new_account() {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	loginpage.Click_create_an_account(driver);
	create_an_account.enter_fullname(driver,"bino");
	create_an_account.enter_email(driver, "binofita_AT@gmail.com");
	create_an_account.enter_number(driver, "12345678");
	create_an_account.enter_password(driver, "1234");
	create_an_account.enter_confirm_password(driver, "1234");
	create_an_account.click_agree_checkbox(driver);
	create_an_account.click_create_account(driver);
}

@Test(priority=7)
public static void tc_06_verify_navigating_to_login_page_from_create_account_page() {
	//loginpage.Verify_create_anaccount(driver);
	create_an_account.scrollToBottom(driver);
	create_an_account.verify_back_to_login(driver);
}
@Test(priority=2)
public static void tc_07_verify_navigating_to_Aura_Technology_Solutions_webpage() {
	loginpage.verify_navigating_to_auto_technology_website(driver);
loginpage.previous_tab_navigation(driver);
}


}



	