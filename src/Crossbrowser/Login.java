package Crossbrowser;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class Login extends baseclass {
	@Test
	 public void loginWithInvalidCredentials() {
		
        driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);

	    	
	    	driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Admin");
	    	driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("admin12");
	        driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);

	        driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();

}}
