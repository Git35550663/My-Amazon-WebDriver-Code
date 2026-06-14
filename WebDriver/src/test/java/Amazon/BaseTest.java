package Amazon;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;

public class BaseTest {

	WebDriver driver;
	
	WebDriverWait wait;
	
	static Actions action;
	
	static TakesScreenshot ts;
	@BeforeClass
	public void openBrowser() 
	{
		 driver = new EdgeDriver();
		
		driver.get("https://www.amazon.in/");
		
		driver.manage().window().maximize();
		
		 wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		JavascriptExecutor js;
		
		 action = new Actions(driver);
		 
		 ts = (TakesScreenshot)driver;
	}
}
