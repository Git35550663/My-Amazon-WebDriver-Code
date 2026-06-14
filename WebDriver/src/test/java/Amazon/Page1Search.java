package Amazon;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Page1Search extends BaseTest {

	
	@Test
	public void getTitle() throws IOException
	{
		SoftAssert softassert = new SoftAssert();
		String expTitle = "amazon.in";
		String actualTitle = driver.getTitle();
		
		Assert.assertEquals(expTitle, actualTitle, "Title doesn't match");
		
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		File target = new File(System.getProperty("user.dir") + "\\Amazon\\Screenshot\\" + System.currentTimeMillis() + ".png");
		
		FileUtils.copyFile(src, target);
	}
	
	
	@Test
	public void searchBox() throws IOException
	{
		driver = new EdgeDriver();
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		WebElement searchBox =	driver.findElement(By.id("twotabsearchtextbox"));

		js.executeScript("arguments[0].value='moto edge 60 pro';", searchBox);
		
		wait = new WebDriverWait(driver, Duration.ofSeconds(4));
		
		List<WebElement> allOptionsdisplayed = driver.findElements(By.id("twotabsearchtextbox"));
		
		for(WebElement options: allOptionsdisplayed)
		{
			options.getText().equalsIgnoreCase("moto edge 60 pro");
			options.click();
			break;
		}
		
		String filePath = System.getProperty("user.dir");
		System.out.println(filePath);
		
		File src = searchBox.getScreenshotAs(OutputType.FILE);
	
		File target = new File(System.getProperty("user.dir") + "\\Amazon\\Screenshot\\" + System.currentTimeMillis() + ".png");
		
		FileUtils.copyFile(src, target);
	}
		
		
		@Test
		public void clickOnBikeImage() throws IOException
		{
			try 
			{
				driver = new EdgeDriver();
				WebElement BikeImage =
				driver.findElement(By.xpath("//div[contains(.,'20d4cf4b-27a3-4486-9f51')]//ul//li[3]//span//img[starts-with(@data-a-hires,'https://m.media-amazon.com/images/I/51T6qCeCZOL._AC_SY400_.jpg')]"));
				
				
				driver.findElement(By.xpath("//img[starts-with(@data-a-hires,'https://m.media-amazon.com/images/I/61AbHzB9gUL._AC_SY400_.jpg')]"));
				
				
				driver.findElement(By.xpath("//a[@href='/l/18049712031/?_encoding=UTF8&ref_=GWCCstore&pd_rd_w=1ifZM&content-id=amzn1.sym.de38a0c8-024a-40fd-aa3f-e3a65ae45176&pf_rd_p=de38a0c8-024a-40fd-aa3f-e3a65ae45176&pf_rd_r=18AE6G4HYDRE9JF0QK59&pd_rd_wg=S7Fdu&pd_rd_r=5dcc2cc0-6ed4-4e5b-8137-d93d1d25f697']"));
				if(BikeImage.isDisplayed())
				{
					BikeImage.click();
				}
			
			File src = BikeImage.getScreenshotAs(OutputType.FILE);
			File target = new File(System.getProperty("user.dir") + "\\Amazon\\Screenshot\\BikeImage" + System.currentTimeMillis() + ".png");
			
			FileUtils.copyDirectory(src, target);
			}catch(Exception e) 
			{
				e.printStackTrace();
			}
			finally {
				System.out.println("Element bike image is found");
			}

		}

		

}
