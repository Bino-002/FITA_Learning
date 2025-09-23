package automation.pages.existing_user;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class existing_user {

 //Job listed page ///\
	//left panel -job listed 
	//Job listed - titlke text 
	// breadcrum -link
	static Scanner txt= new Scanner(System.in);
	static String job_listed_xpath ="//*[contains(@class,'nav-link collapsed')]";
	int  sno=1;
	int no_of_row;
	int Job_Category =1;
	int role=2;
	int job_disctiption=3;
	int action=4;
	static String search_xpath ="//*[contains(@class,'Table-input')]";
	static String results_per_page_xpath ="//*[contains(@class,'Table-selector')]";
	static String S_No_table_xpath="//*[contains(@class,'table datatable')]//tr[1]//*[contains(text(),'S.No')]";
    static String Job_Catogery_table_Xpath="//*[contains(text(),'Job Category')]";	
	static String role_table_xpth ="//*[contains(text(),'Role')]";
	static String Action_table_xpath ="//*[contains(text(),'Job Description')]";
	
	static String s_nos_xpath="(//*[contains(@id,'search_table_body')]//th[sno])[no_of_row]";
	static String job_catogeries_xpath ="(//*[contains(@id,'search_table_body')]//td[Job_Category])[no_of_row]";
	static String role_xpath ="(//*[contains(@id,'search_table_body')]//td[role])[no_of_row]";
	static String job_discrition_xpath ="(//*[contains(@id,'search_table_body')]//td[job_disctiption])[no_of_row]";
	static String Action_xpath ="(//*[contains(@id,'search_table_body')]//td[action])[no_of_row]";
	
	
	public static void searchjobs(WebElement driver) {
		WebElement element = driver.findElement(By.xpath(search_xpath));
		System.out.println("Enter text to search ");
		String input=txt.nextLine();
		element.sendKeys(input);
		//for(int i =0;i<=)
		//Select new = Select(element);
	}


	private static Object Select() {
		// TODO Auto-generated method stub
		return null;
	}
}
