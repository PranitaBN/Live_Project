package TestNGAnnotation;

import org.testng.annotations.Test;

public class AnnotationDemo {
	
	@Test
	void openapp()
	{
		System.out.println("opening application...");
	}
	@Test
	void login() 
	{
		System.out.println("login to application....");
	}
	
	@Test
	void logout() 
	{
		System.out.println("logout from the application...");
	}

}
