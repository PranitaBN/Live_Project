package Swiggy;


	
	import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
	 
	public class Test {
		
		WebDriver driver;
		
		public Test(WebDriver driver)
		{
			this.driver = driver;
		}
		
		//locator
		
		By searchbox = By.xpath("//div[@class='sc-aXZVg iGFOtL']");
		By entervalue = By.xpath("//input[@type='text']");
		By searchelement =By.xpath("//img[@src='https://media-assets.swiggy.com/swiggy/image/upload/fl_lossy,f_auto,q_auto,w_112,h_112,c_fill/athzkxrbi8gogwubrhyk']");
		
	
		By selectDishe = By.xpath("//*[text()='Dishes']");
		
		By sortby = By.xpath("//button[@data-testid=\"search-sort\"]");
		By rating = By.xpath("//button[2]/span/span[2][@data-type=\"sort-item\"]");
		By fastDelivery = By.xpath("//button[@data-testid=\"SLA-40-facet\"]");
		By rated4 =By.xpath("//button[@data-testid='RATING-4-facet']");
		By image = By.xpath("//img[@src=\"https://media-assets.swiggy.com/swiggy/image/upload/fl_lossy,f_auto,q_auto,w_208,h_208,c_fit/FOOD_CATALOG/IMAGES/CMS/2025/1/8/11316dcf-48fc-4431-9ee6-0d9d723336bb_8c0bca1b-b5e6-40d6-af86-ff079d1ade72.jpg\"]");
		
		By Add = By.xpath("//body/div[2]/div/div/div[1]/div/div/div/div/div/div/button[2]");
		
		//action
		public void activesearchbox()
		{
			driver.findElement(searchbox).click();
		}
		
		public void enterinput()
		{
			driver.findElement(entervalue).sendKeys("ghee idli");
		}
		
		public void selectelement()
		{
			driver.findElement(searchelement).click();
		}
		
	public void selectdishes1()
		{
			driver.findElement(selectDishe).click();
		}
	

	
	public void clicksortby()
	{
		driver.findElement(sortby).click();
	}
	
	public void clickonratting()
	{
		driver.findElement(rating).click();
	}
	
	public void clickonfastdelivery()
	{
		driver.findElement(fastDelivery).click();
	}
	
	public void clickonrated()
	{
		driver.findElement(rated4).click();
	}
	
	public void clickonimage()
	{
		driver.findElement(image).click();
	}
	
	public void Addtocard()
	{
		driver.findElement(Add).click();
	}
	
	public void screenshots() throws IOException
	{
		
				TakesScreenshot ts=(TakesScreenshot)driver;
				File sourcefile=ts.getScreenshotAs(OutputType.FILE);
				
				File targetfile=new File(System.getProperty("user.dir")+"\\Screenshots\\Swiggypage.png");
				FileUtils.copyFile(sourcefile, targetfile);
			
	}
	
	
		
	}


