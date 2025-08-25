package liveproject;

import java.io.File;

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
	
	By searchbox = By.xpath("//a[@aria-label='Search for products']");
	By searchproductintextbox =By.xpath("//input[@type='text']");
	By selectelement = By.xpath("//li[@id='heritage milk:MANUAL:8ed26cb7-eb7d-4b7b-8d8c-3e93d5855bdd']");
	//By clickonelement = By.
	By clickonelement = By.xpath("//*[text()=\"Hershey's Coffee Mocha Flavoured Milkshake\"]");
	//By selectimg = By.xpath("//img[@alt='Sids Farm Skim Milk']");
	
	
	//Action 
	public void searchboxtext() 
	{
	    driver.findElement(searchbox).click();
	}
	
	public void searchproduct() 
	{
		driver.findElement(searchproductintextbox).sendKeys("milk");
	}
	
	public void searchelelement() 
	{
		driver.findElement(selectelement).click();
	}
	
	public void clickelement() 
	{
		driver.findElement(clickonelement).click();
	}
	
	public void TakeScreenshot() {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File desti1 = new File(System.getProperty("user.dir")+"\\Screenshot\\Selectelement.png");
		src.renameTo(desti1);
	}
	
	public void imgselect() 
	{
	//	driver.findElement(selectimg).click();
	}


}
