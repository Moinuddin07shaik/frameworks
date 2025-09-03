package TestNg;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.google.common.io.Files;

public class Secondscript {
  @Test
  public void google() throws InterruptedException, IOException {
	  
	  
	  WebDriver driver = new ChromeDriver();
      driver.get("https://www.google.com/");
      String pageUrl = driver.getCurrentUrl();
      System.out.println(pageUrl);
      driver.manage().window().maximize();
      driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
      driver.findElement(By.xpath("//a[@aria-label='Google apps']")).click();
      driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
      WebElement element = driver.findElement(By.xpath("//iframe[@role=\"presentation\"]"));
      driver.switchTo().frame(element);
      driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
      driver.findElement(By.xpath("//span[text()='YouTube']")).click();
      String youtubeurl = driver.getCurrentUrl();
      System.out.println(youtubeurl);
      driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
      
      File f = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
 	 
  	Files.copy(f, new File("C:\\Users\\Mohiddin Shaik\\Downloads\\ScreenShort\\screenshot01.png"));
      driver.quit();
  }
}
