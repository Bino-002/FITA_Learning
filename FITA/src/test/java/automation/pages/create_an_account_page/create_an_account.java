package automation.pages.create_an_account_page;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import automation.drivers.seleniumDriver;
public class create_an_account {

	
	//Management Tool- text
	//Create an Account- text
	//Enter your personal details to create account- text
	//Full Name- inputbox
	//Your Email- inputbox 
	//Your Mobile Number- input box 
	//Your Password- input box
	//Confirm Password- input box 
	//I agree and accept the terms and conditions- text 
	//create account- button
	//Already have an account? Log in- text 
	//Designed by Aura Technology Solutions- text 
	//backtotop- Link
	static Scanner text = new Scanner(System.in);
	static Scanner number = new Scanner(System.in);

	static String Managementtool_link_xpath="//span[@class='d-none d-lg-block']"; 
	static String createanaccount_link_xpath="card-title text-center pb-0 fs-4";
	static String center_txtbox_xpath="//*[contains(@class,'text-center small')]";
	static String fullname_txtbox_xpath="//*[contains(@name,'createName')]";
	static String youremail_txt_box_xpath="//*[contains(@name,'createEmail')]";
	static String mobilenumber_txtbox_xpath="//*[contains(@name,'createMobNum')]";
	static String yourpassword_txtbox_xpath="//*[contains(@name,'createPassword')]";
	static String confirmpassword_txtbox_xpath="//*[contains(@name,'createConfirmPassword')]";
	static String agree_txt_xpath="//*[contains(@class,'form-check-label')]";
	static String checkbox_xpath="//*[contains(@id,'acceptTerms')]";
	static String createaccount_button_xpath="//*[contains(@name,'newUser_signup_submit')]";
	static String credits_txt_xpath="//*[contains(@class,'credits')]";
	static String backtotop_link_xpath="//*[contains(@class,'bi bi-arrow-up-short')]";
	static String login_link_xpath="//*[contains(text(),'Log in')]";
	
	public static void verify_managementtool_text(WebDriver driver, String value,String msg) {
//		WebElement element =driver.findElement(By.xpath(Managementtool_link_xpath));
//		System.out.println("Enter top text");
//		String user_input_top_txt =text.nextLine();
//		String txt = element.getText();
//		
//		if(txt==user_input_top_txt) {
//			System.out.println("Management tool text is available and test step passed ");
//		}else {
//			System.out.println("Step failed ");
//		}
		seleniumDriver.verify_text(driver, Managementtool_link_xpath, "xpath", value, msg);

	}
	public static void verify_create_an_acc_txt(WebDriver driver, String value ,String msg) {
		seleniumDriver.verify_text(driver, createanaccount_link_xpath, "xpath", value , msg);
		
	}
	public static void enter_fullname(WebDriver driver, String value) {
//		WebElement element =driver.findElement(By.id(fullname_txt_box_xpath));
//		System.out.println("enter full name");
//		String user_input=text.nextLine();
//		element.sendKeys(user_input);
		seleniumDriver.enterintofeild(driver, fullname_txtbox_xpath, "xpath", value);
	}
	public static void enter_email(WebDriver driver,String value) {
		seleniumDriver.enterintofeild(driver, youremail_txt_box_xpath, "xpath", value);
	}
	public static void enter_number(WebDriver driver,String value) {
		seleniumDriver.enterintofeild(driver, mobilenumber_txtbox_xpath, "xpath", value);
	}
	public static void enter_password(WebDriver driver, String value) {
		seleniumDriver.enterintofeild(driver, yourpassword_txtbox_xpath, "xpath", value);
	}
	public static void enter_confirm_password(WebDriver driver,String value) {
		seleniumDriver.enterintofeild(driver, confirmpassword_txtbox_xpath, "xpath", value);
	}
	public static void verify_tc_text(WebDriver driver, String value, String msg) {	
		seleniumDriver.verify_text(driver, agree_txt_xpath, "xpath", value, msg );
		
	
	}
	public static void click_agree_checkbox(WebDriver driver) {
//		WebElement element =driver.findElement(By.className(checkbox_xpath));
//		element.click();
     seleniumDriver.clickElement(driver, checkbox_xpath, "xpath");
	}
	public static void click_create_account(WebDriver driver) {
		
	     seleniumDriver.clickElement(driver, createaccount_button_xpath, "xpath");
		    System.out.println("TC_05 Executed");


	}
	public static void cedits_text(WebDriver driver, String value, String msg) {
//		WebElement element =driver.findElement(By.className(credits_txt_xpath));
//		
//		
//		System.out.println("Enter credits text");
//		String user_input_top_txt =text.nextLine();
//		String txt = element.getText();
//		
//		if(txt==user_input_top_txt) {
//			System.out.println("test step passed- credits text available");
//		}else {
//			System.out.println("Step failed ");
//		}
		seleniumDriver.verify_text(driver, credits_txt_xpath, "xpath", value ,msg);
		
	}
	
	public static void verify_back_to_top(WebDriver driver) {
		
		seleniumDriver.clickElement(driver, backtotop_link_xpath, "xpath");
	}
	public static void verify_back_to_login(WebDriver driver) {
		seleniumDriver.clickElement(driver, login_link_xpath, "xpath");
	    System.out.println("TC_06 Executed");

	}
	public static void scrollToBottom(WebDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }
}
