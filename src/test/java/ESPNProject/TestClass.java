package ESPNProject;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;

public class TestClass {
	
	WebDriver driver;
	
	
	@BeforeClass
	public void setupESPN() 
	{
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.espn.in");
		driver.manage().window().maximize();
	}
	
	@org.testng.annotations.Test
	public void search_button() throws InterruptedException, IOException 
	
	{
		Pageclass page = new Pageclass(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		page.chess_button();
		Thread.sleep(1000);
		page.top_eventbutton();
		Thread.sleep(1000);
		page.particular_event();
		Thread.sleep(1000);
		page.searchbar();
		//page.searchbar2();
		Data_Driven data = new Data_Driven();
		page.searchbar2(data.readData(0,0));
		
	}
	

	
	@AfterTest
	public void tearDown() 
	{
		//driver.quit();
	}
	
	
	

}
