package TestNg;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataprovider {
	 WebDriver driver;
	  @BeforeMethod
	  public void SetUp() {
		  
		   driver = new ChromeDriver();
	      driver.get("https://demo.automationtesting.in/SignIn.html");
	      String pageUrl = driver.getCurrentUrl();
	      System.out.println(pageUrl);
	      driver.manage().window().maximize();
	      driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
  }
          @DataProvider(name="Credentials")
	      public static Object [][] getDataProviderDetails(){
	    	  
	    	  return new Object [][] {
	    		  {"moinuddinshaik7089", "Moin@7089"},{"moinuddin","Shaik7894"}
	    	  } ; 
	      }
          
         @Test(dataProvider="Credentials") 
         
	    public void login(String un,String pwd) {

	      driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys(un);
	      driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys(pwd);
	      
  }
}
