package Swiggy;


	
import java.io.IOException;
import java.time.Duration;
	 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
	 
       public class Base {
		
		WebDriver driver;
		Test activesearchbox;
		
		@BeforeClass
		public void swiggy()
		{
			driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://www.swiggy.com/");
			driver.manage().window().maximize();
			
		}
		
		@org.testng.annotations.Test
		public void searchbox() throws InterruptedException, IOException
		{
			Test activesearchbox = new Test(driver);
			activesearchbox.activesearchbox();
			Thread.sleep(2000);
			
			activesearchbox.enterinput();
			Thread.sleep(2000);
			
			activesearchbox.selectelement();
			Thread.sleep(2000);
			
			activesearchbox.selectdishes1();
			Thread.sleep(2000);
			
			//activesearchbox.screenshots();
	       // Thread.sleep(2000);
	        
	        
	        activesearchbox.clicksortby();
	        Thread.sleep(5000);
	        
	        activesearchbox.clickonratting();
	        Thread.sleep(4000);
	        
	        activesearchbox.clickonfastdelivery();
	        Thread.sleep(2000);
	        
	        activesearchbox.clickonrated();
	        Thread.sleep(2000);
	        
	        activesearchbox.clickonimage();
	        Thread.sleep(5000);
	        
	        activesearchbox.Addtocard();
	        Thread.sleep(2000);
	        
	        activesearchbox.screenshots();
	        Thread.sleep(2000);
		}
		
		@AfterTest
		void teardown() {
			
				//driver.quit();
			}
		
		
	 
	}
		
		
	 
	


