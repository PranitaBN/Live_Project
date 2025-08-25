import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://practice.expandtesting.com/tables");
		driver.manage().window().maximize();


		//total no of rows
		int rows=driver.findElements(By.xpath("//table[@id=\"table1\"]/tbody/tr")).size();
		System.out.println("size of rows is:"+rows);

		//total no of column
		int cols= driver.findElements(By.xpath("//table[@id=\"table1\"]/thead/tr/th")).size();
		System.out.println("size of column is:"+cols);

		//retrive specific row/column of table
		String value=driver.findElement(By.xpath("//table[@id=\"table1\"]//tr[4]/td[1]")).getText();
	    System.out.println("the value is:"+value);

		//retrive all the data from table
		System.out.println("data from table......");
		for(int r=1; r<=rows; r++)
		  {
			for(int c=1; c<=cols; c++)
			     {
					String data=driver.findElement(By.xpath("//table[@id=\"table1\"]//tr["+r+"]/td["+c+"]")).getText();
					System.out.print(data+"  ");
				}
				System.out.println();
				}
		 
				
		 
		

	

	}
}
