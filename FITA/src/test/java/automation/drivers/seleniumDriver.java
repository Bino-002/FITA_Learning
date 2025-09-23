package automation.drivers;



import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import automation.utility.utility;

public class seleniumDriver {

	// method for by type
	// method for find element
	// method for functanality 

	// method for by type
	public static By getByType(String locator, String locatorType) {
		By result = null;

		if (locatorType.equals("id")) {
			result = By.id(locator);
			return result;
		} else if (locatorType.equals("class")) {
			result = By.className(locator);
			return result;
		} else if (locatorType.equals("name")) {
			result = By.name(locator);
			return result;
		} else if (locatorType.equals("xpath")) {
			result = By.xpath(locator);
			return result;
		} else if (locatorType.equals("tagname")) {
			result = By.tagName(locator);
			return result;
		} else if (locatorType.equals("css selector")) {
			result = By.cssSelector(locator);
			return result;
		}

		return result;
	}

	// method for find element
	public static WebElement findelement(WebDriver driver, String locator, String locatorType) {
		By byType = getByType(locator, locatorType);
		WebElement element = driver.findElement(byType);

		return element;

	}
	
	// method for functanality 
	public static void clickElement(WebDriver driver,String locator, String locatorType) {
		
		
		try {
			WebElement element =findelement(driver, locator, locatorType);
			element.click();
			utility.generatereport("Data Sent to the field  using Element '" + locatorType + "': " + locator);
			
		}catch(Exception e){
			utility.generatereport("Data Cannot be sent to the field with '" + locatorType + "': " + locator + "Captured with Exception " + e);
			
		}
	}
	
	
	
	
	
   public static void enterintofeild (WebDriver driver,String locator,String locatorType,String value) {
	  try {
	   WebElement element =findelement(driver ,locator,locatorType);
	   element.sendKeys(value);
	   utility.generatereport("Enter data into '" + locatorType + "': " + locator);
	  }catch(Exception e ){
		  utility.generatereport("Failed to enter data into '" + locatorType + "': " + locator);
	  }
   }
   public static void verify_text(WebDriver drive, String locator, String locatorType, String value, String msg) {
	  
	   try {
	   WebElement element = findelement(drive, locator, locatorType);
	  String txt_on_screen= element.getText();
	  
	   if(txt_on_screen.equals(value)) {
		   System.out.println(msg);
	   }else {
	   System.out.println(msg);
	   }
	   utility.generatereport("Text present in '" + locatorType + "': " + locator);
	   }catch(Exception e) {}
	   utility.generatereport("Failed to find text '" + locatorType + "': " + locator);
   }
   
   public static void dropdown_byvalue(WebDriver driver,String locator, String locatorType, String value) {
	   try {
	   WebElement element = findelement(driver, locator , locatorType);
		Select option = new Select(element);
		option.selectByValue(value);
		 utility.generatereport("selected dropdown value '" + locatorType + "': " + locator);
	   }catch(Exception e) {
		   utility.generatereport("Failed to selectdrop downvalue '" + locatorType + "': " + locator);
	   }
   }
   
   
   public static void dropdown_byvisibletext(WebDriver driver,String locator, String locatorType, String value) {
	  try {
	   WebElement element = findelement(driver, locator , locatorType);
	//   Select option= Select(element);
		Select option = new Select(element);
		option.selectByVisibleText(value);
		utility.generatereport("Element is visible  '" + locatorType + "': " + locator);
	  }catch(Exception e) {
		  utility.generatereport("Element is not visible '" + locatorType + "': " + locator);
	  }
   }
   
   
   
   
		public static void mouse_hover_movetoelement(WebDriver driver, String locator, String locatorType, String options) {
			try {
			WebElement element = findelement(driver, locator, locatorType);
			Actions action = new Actions(driver);
			action.moveToElement(element).perform();
			utility.generatereport("Mouse hover catpured'" + locatorType + "': " + locator);
			}catch(Exception e) {
				utility.generatereport("Failed capture mouse hover '" + locatorType + "': " + locator);
			}
		}
		public static void mouse_hover_click(WebDriver driver, String locator, String locatorType, String options) {
			WebElement element = findelement(driver, locator, locatorType);
			Actions action = new Actions(driver);
			action.click(element).build().perform();
		}
		public static void verify_element(WebDriver driver,String locator, String locatorType, String msg ) {
			try {
			WebElement element = findelement(driver, locator, locatorType);
			//element.isDisplayed();
			if(element.isDisplayed()) {
				System.out.println(msg);
			}else {
				System.out.println(msg);
				utility.generatereport("Element verified '" + locatorType + "': " + locator);
			}
			}catch(Exception e ){
				utility.generatereport("Failed to verify element '" + locatorType + "': " + locator);
			}
		}
		
		
		public static void check_url(WebDriver driver, String locator,String locatorType,String value) {
			
		}
		public static void scrollToBottom(WebDriver driver) {
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	    }
   }

