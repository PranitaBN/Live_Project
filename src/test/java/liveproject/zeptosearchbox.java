package liveproject;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class zeptosearchbox {
	
	WebDriver driver;
	Test searchproduct;
	
	@BeforeTest
	 public void setup() 
	{
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.zeptonow.com");
		driver.manage().window().maximize();
		
		
	}
	@org.testng.annotations.Test
	public void Entervalue() throws InterruptedException
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		 Test searchproduct = new Test(driver);
		searchproduct.searchboxtext();
		Thread.sleep(2000);
		searchproduct.searchproduct();
		Thread.sleep(2000);
		searchproduct.searchelelement();
		//JavascriptExecutor js =(JavascriptExecutor)driver;
		//js.executeScript("argument[0].scrollintoview()",searchproduct.selectelement );
		//js.executeScript("window. scrollBy(0, 400)");
		Thread.sleep(5000);
		searchproduct.clickelement();
		Thread.sleep(5000);
		searchproduct.TakeScreenshot();
		//searchproduct.imgselect();
	}
	
	
	//@AfterTest
	public void teardown() 
	{
		driver.quit();
	}
	

}
