package automation.pages.onboarding.documents_upload;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import automation.drivers.seleniumDriver;

public class documents_upload {

	
	
	static String document_type_dropdown_xpath="//select[contains(@class,'form-select')]";
	static String button_mousehover_xpath="";
	
	
	public static void drop_down_doc_type(WebDriver driver ) {
		seleniumDriver.dropdown_byvalue(driver, document_type_dropdown_xpath, "xpath", "aadhar");
	}
	public static void hover_choose_file(WebDriver driver) {
		seleniumDriver.mouse_hover_movetoelement(driver, button_mousehover_xpath, "xpath","");
	}
	
}
