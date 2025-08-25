package ESPNProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Pageclass {
	
	
	WebDriver driver;
	//constructor
 
	public Pageclass(WebDriver driver)
	{
		this.driver=driver;
	}
	//Locators
 
	//through selectors hub first click second option from right side ,select the format as per your req and then click on third option to get multiple locators from a whole page in one shot
	By chess_button = By.xpath("//span[@class='link-text'][normalize-space()='Chess']"); 
	By top_eventbutton = By.xpath("//button[@class='button button-filter sm dropdown-toggle current-league-name']");
	By particular_event = By.xpath("//a[@data-league='fifa.worldq.afc']");
	By searchbar = By.xpath("//a[@class='icon-font-after icon-search-thin-solid-after']");
	By searchbar2 = By.xpath("//input[@id='global-search-input']");

	
	public void chess_button()
	{
		driver.findElement(chess_button).click();
		
	}	
	
	
     public void top_eventbutton()
	 {
		 driver.findElement(top_eventbutton).click();
	 }
	 public void particular_event() 
	 {
		 driver.findElement(particular_event).click();
	 }
	 
	 public void searchbar() 
	 {
		 driver.findElement(searchbar).click();
	 }
	 public void searchbar2(String Product) 
	 {
		 driver.findElement(searchbar2).sendKeys(Product);
	 }
	 
	

}
