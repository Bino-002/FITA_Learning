package automation.pages.loginpage;
import org.openqa.selenium.WebDriver;
import automation.drivers.seleniumDriver;
import automation.drivers.webDriver;
import automation.utility.utility;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class loginpage {

	static String email_textbox_xpath="//*[contains(@id,'email')]";
	static String password_textbox_xpath="//*[contains(@type,'password')]";
	static String loginwithotp_button_xpath="//*[contains(text(),'Login With OTP')]";
	static String loginwithpassword_button_xpath="//*[contains(text(),'Login With Password')]";
	static String Wrong_email_alert_message_xpath="//*[contains(text(),'Email does not exist with Database')]";
	static String Wrong_password_alert_message_xpath="//*[contains(text(),'Email or Password is incorrect')]";
    static String management_text_xpath ="//*[contains(@class,'logo d-flex align-items-center w-auto')]//*[contains(text(),'Management Tool')]";
    static String create_account_link_Xpath="//*[contains(text(),'Create an account')]";
    static String  Aura_Technology_Solutions_link_xpath= "//*[contains(text(),'Aura Technology Solutions')]";
	
	public static void enter_email(WebDriver driver, String email) {
//		WebElement element=driver.findElement(By.id(email_textbox_id));
//		
		seleniumDriver.enterintofeild(driver, email_textbox_xpath, "xpath",email);
		//element.sendKeys(value);
	}
	public static void enter_password(WebDriver driver, String password) {
		seleniumDriver.enterintofeild(driver, password_textbox_xpath, "xpath", password);
	}
	
	public static void click_loginwithotp(WebDriver driver) {
//		WebElement element=driver.findElement(By.id(loginwithotp_button_id));
//		element.click();
		seleniumDriver.clickElement(driver, loginwithotp_button_xpath, "xpath");
	}
	public static void click_loginwithpassword(WebDriver driver){
		seleniumDriver.clickElement(driver, loginwithpassword_button_xpath, "xpath");

	}
	
	
//	public static void loginwithpassword(WebDriver driver, String email,String password ) {
//		enter_email(driver, email);
//		enter_password(driver, password);
//		click_loginwithpassword(driver);
//		//emter_email(driver, "bino@gmail.com");
//		
//	}
	public static void click_loginwithotp(WebDriver driver, String email,String password ) {
		enter_email(driver, email);
		//enter_password(driver, password);
		click_loginwithotp(driver);
		
	}
	public static void enter_incorrect_email(WebDriver driver,String value, String msg ,String msg_1) {
		seleniumDriver.verify_text(driver, Wrong_email_alert_message_xpath, "xpath", value, msg);
	    seleniumDriver.verify_element(driver,Wrong_email_alert_message_xpath ,"xpath", msg_1);
	    System.out.println("TC_02 Executed");

	}
	public static void enter_incorrect_password(WebDriver driver, String value ,String msg, String msg_1) {
		seleniumDriver.verify_text(driver, Wrong_email_alert_message_xpath, "xpath", value, msg);
	    seleniumDriver.verify_element(driver,Wrong_email_alert_message_xpath, "xpath", msg_1);
	    System.out.println("TC_03 Executed");
	}
	
	public static void verify_management_text(WebDriver driver,String value, String msg) {
		seleniumDriver.verify_text(driver, management_text_xpath, "xpath", value, msg);
	    System.out.println("TC_04 Executed");

	}
	
	public static void Click_create_an_account(WebDriver driver) {
		seleniumDriver.clickElement(driver,create_account_link_Xpath, "xpath");
		
	}
	
	public static void verify_navigating_to_auto_technology_website(WebDriver driver) {
		seleniumDriver.clickElement(driver, Aura_Technology_Solutions_link_xpath, "xpath");
	    System.out.println("TC_07 Executed");

		
	}
	
	public static void previous_tab_navigation(WebDriver driver) {
		// TODO Auto-generated method stub
		try {
		driver.navigate().back();
		utility.generatereport("page navigated back");
		}catch(Exception e){
			utility.generatereport("Failed to navigate to previous tab");
		}
	}
}
