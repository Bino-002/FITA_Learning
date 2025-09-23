package automation.drivers;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public  class webDriver {

	static String Browserpath= "C:\\Users\\bino.m\\eclipse-workspace\\FITA\\src\\test\\java\\automation\\config_file\\chromedriver.exe";
	static String Browerstype="WebDriver.chrome.driver";
    static String url="https://portal.aurats.com/index";
	
	public static WebDriver setup() {
		System.setProperty(Browserpath, Browerstype);
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		return driver;

	}
	
}
