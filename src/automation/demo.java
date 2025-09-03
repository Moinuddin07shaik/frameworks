package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo {
	 public static void main(String[] args) throws InterruptedException { 
	      
		  
		   
	   WebDriver driver = new ChromeDriver(); 
	  
	        // Open the website 
	        driver.get("https://zzqi-012.dx.commercecloud.salesforce.com/on/demandware.store/Sites-RefArch-Site/en_US"); 
	        driver.manage().window().maximize(); 
	        Thread.sleep(2000); 
	        
	 //Singin link
	        
	      String singinlink = driver.getCurrentUrl();
	      
	      System.out.println(singinlink);
	      
	 //singin 
	      
	    driver.findElement(By.xpath("//div[@class='user mr-3 d-none d-lg-flex']/descendant::span[@class='signin']")).click();
	        
	// login
	   driver.findElement(By.xpath("//input[@id='login-form-email']")).sendKeys("Userid");
	   
	   driver.findElement(By.xpath("//input[@id='login-form-password']")).sendKeys("pass");
	   
	 //  driver.findElement(By.xpath("//button[text()='Login']")).click();
	   
	   
	        // Close the browser 
	      //  driver.quit(); 
	    } 

	    } 


