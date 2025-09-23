package automation.pages.onboarding;

import java.util.Scanner;
import automation.drivers.seleniumDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class onboarding {

	// management tool -text
	// menu - link
	// Basic Details - text
	// note - text
	// full_name - text_box
	// contact number - text_box
	// email_id - text_box
	// aleternate mobile number - text_box
	// current address - text_box
	// permanent address - text_box
	// faters name - text_box
	// mothers name - text_box
	// parents contact number - text_box
	// next - button
	// back to top - link
	// notification- link
	// chat- link
	// profile -link
	static Scanner text = new Scanner(System.in);
	static Scanner number = new Scanner(System.in);

	static String Managementtool_link_xpath = "//span[@class='d-none d-lg-block']";
	static String menu_xpath = "//*[contains(@class,'toggle-sidebar-btn')]";
	static String full_name_xpath = "//input[@placeholder='Full Name']";
	static String contact_number_xpath = "//input[@placeholder='Contact Number']";
	static String email_id_xpath = "//input[@placeholder='Email Address']";
	static String alternative_number_xpath = "//input[@id='alternateContactNumber']";
	static String current_address_xpath = "//*[contains(@placeholder,'Current Address')]";
	static String permanent_address_xpath = "//*[contains(@placeholder,'Permanent Address')]";
	static String Father_name_xpath = "//*[contains(@placeholder,'Father Name')]";
	static String Mother_Name_xpath = "//*[contains(@placeholder,'Mother Name')]";
	static String parent_Number_xpath = "//*[contains(@placeholder,'Parent Contact Number')]";
	static String backtotop_link_class_xpath = "//*[contains(@class, 'back-to-top')]";

	public static void verify_managementtool_text(WebDriver driver,String value,String msg) {
		seleniumDriver.verify_text(driver, Managementtool_link_xpath, "xpath", value, msg);
	}

	public static void verify_click_menu(WebDriver driver) {
//		WebElement element = driver.findElement(By.xpath(menu_xpath));
//		element.click();
		seleniumDriver.clickElement(driver, menu_xpath, "xpath");
	}

	public static void verify_full_name(WebDriver driver,String value) {

		seleniumDriver.verify_text(driver, full_name_xpath, "xpath", value,"");
	}

	public static void verify_contact_number(WebDriver driver,String value,String msg) {

		seleniumDriver.verify_text(driver, contact_number_xpath, "xpath", value,msg);

	}

	public static void verify_email_id(WebDriver driver,String value,String msg) {

		seleniumDriver.verify_text(driver, email_id_xpath, "xpath", value, msg);

	}

	public static void enter_alternative_number(WebDriver driver,String value,String msg) {

		seleniumDriver.verify_text(driver, alternative_number_xpath, "xpath", value, msg);

	}

	public static void enter_current_address(WebDriver driver) {
//		WebElement element = driver.findElement(By.xpath(current_address_xpath));
//		String user_input_top_txt = text.nextLine();
//		element.sendKeys(user_input_top_txt);
		seleniumDriver.enterintofeild(driver, current_address_xpath, "xpath", "sample_address");
	}

	public static void enter_permanent_address(WebDriver driver) {

		seleniumDriver.enterintofeild(driver, permanent_address_xpath, "xpath", "sample_address");

	}

	public static void enter_Father_name(WebDriver driver) {

		seleniumDriver.enterintofeild(driver, Father_name_xpath, "xpath", "fater_name");

	}

	public static void enter_Mother_Name(WebDriver driver) {

		seleniumDriver.enterintofeild(driver, Mother_Name_xpath, "xpath", "fater_name");

	}

	public static void enter_parent_contact_number(WebDriver driver) {

		seleniumDriver.enterintofeild(driver, Mother_Name_xpath, "xpath", "fater_name");

	}

	public static void verify_back_to_top(WebDriver driver) {

		seleniumDriver.clickElement(null, backtotop_link_class_xpath, "xpath");
	}

}
