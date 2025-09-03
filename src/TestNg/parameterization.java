package TestNg;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.google.common.io.Files;

public class parameterization {
	WebDriver driver;
  @BeforeMethod
  public void login(String un,String pwd) {
	  
	   driver = new ChromeDriver();
      driver.get("https://demo.automationtesting.in/SignIn.html");
      String pageUrl = driver.getCurrentUrl();
      System.out.println(pageUrl);
      driver.manage().window().maximize();
      driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
      
      driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys(un);
      driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys(pwd);
      
  }
  @Test
  public void ScreenShort() throws IOException {
	  
	  File f = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	 
	Files.copy(f, new File("C:/Users/Chait/Desktop/Screenshots/screenshot01.png"));
  }
}
