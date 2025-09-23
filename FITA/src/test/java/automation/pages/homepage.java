package automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import automation.drivers.seleniumDriver;

public class homepage {
//Management tool - text 
//Breadcrum 
//new user - button 
//Existing user - button 
//onboarding - buttton 
//notification - Link
//chat- Link
//profile - Link 
//account settings - Link 
//sign out - Link	
	
	
	static String Managementtool_link_xpath="//span[contains(text(),'Management Tool')]";
	static String breadcrum_link_id="//*[contains(@class,'bi bi-list toggle-sidebar-btn')]";
	static String newuser_button_xpath="//*[contains(text(),'New')]";
	static String existinguser_employee_button_xpath="//*[contains(text(),'Existing')]e";
	static String onbarding_button_xpath="//A[contains(text(),'Onboarding')]";
	static String notification_icon_class="//*[contains(@class,'bi bi-bell')]";
	static String chat_icon_class="//*[contains(@class,'bi bi-chat-left-text')]";
	static String profile_icon_class="nav-link nav-profile d-flex align-items-center pe-0";
	static String userselection_text_xpath="//*[contains(text(), 'User Selection')]";
	static String ChooseAppropriateCategory_text_xpath="//*[contains(text(), 'Choose Appropriate Category')]";
	static String profile_icon_xpath="//*[contains(@class,'ps-2')]";
	static String signout_span_xpath="//*[contains(text(),'Sign Out')]";
	
	
	public static void  managementtool_text(WebDriver driver ,String value, String msg) {
		seleniumDriver.verify_text(driver, Managementtool_link_xpath, "xpath",value,msg);		
		
	}

   public static void breadcrum(WebDriver driver,String value,String msg) {
	 //  WebElement element = driver.findElement(By.id(breadcrum_link_id));
		seleniumDriver.verify_text(driver, breadcrum_link_id, "xpath", value,msg);

	   
   }
   public static void verify_newuser(WebDriver driver,String value,String msg) {
	  // WebElement element = driver.findElement(By.name(newuser_button_name));
		seleniumDriver.verify_text(driver, newuser_button_xpath, "xpath", value,msg);

	   
   }
	public static void verify_existinguser(WebDriver driver,String value,String msg) {
		//WebElement element =driver.findElement(By.name(existinguser_employee_button_name));
		seleniumDriver.verify_text(driver, existinguser_employee_button_xpath, "xpath", value,msg);

	}
	
	public static void verify_onboarduser(WebDriver driver,String value,String msg) {
		//WebElement element =driver.findElement(By.name(onbarding_button_name));
		seleniumDriver.verify_text(driver, onbarding_button_xpath, "xpath", value,msg);

	}
	public static void verify_notificationicon(WebDriver driver,String value) {
		
		seleniumDriver.verify_element(driver, notification_icon_class, "xpath", value);
	}
	public static void verify_chaticon(WebDriver driver, String value) {
		
		seleniumDriver.verify_element(driver, chat_icon_class, "xpath", value);
	}
	public static void profileicon(WebDriver driver,String value,String msg) {
		//WebElement element =driver.findElement(By.className(profile_icon_class));
		seleniumDriver.verify_text(driver, profile_icon_class, "xpath", value,msg);
	}
	public static void userselection(WebDriver driver, String value,String msg) {
		//WebElement element =driver.findElement(By.className(userselection_text_xpath));
		seleniumDriver.verify_text(driver, userselection_text_xpath, "xpath", value,msg);
	}
	public static void Choose_Appropriate_Category(WebDriver driver,String value,String msg) {
		//WebElement element =driver.findElement(By.className(ChooseAppropriateCategory_text_xpath));
		seleniumDriver.verify_text(driver, ChooseAppropriateCategory_text_xpath, "xpath", value,msg);

	}
	
	public static void verify_signout(WebDriver driver) {
		seleniumDriver.clickElement(driver, profile_icon_xpath, "xpath");
		seleniumDriver.clickElement(driver, signout_span_xpath, "xpath");
		System.out.println("TC_01_Executed");
	}
	
}