package automation;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class demo1 {
	 
	 static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException { 
		 
	       
         driver = new ChromeDriver(); 
 
        // Open the website 
        driver.get("https://zzqi-012.dx.commercecloud.salesforce.com/on/demandware.store/Sites-RefArch-Site/en_US"); 
        driver.manage().window().maximize(); 
        Thread.sleep(2000); 
 
        // Hover and click on the submenu ("New Arrivals", "Womens") 
        hoverAndSelectSubMenu(driver, "Women", "Clothing"); 
        Thread.sleep(3000); 
        driver.navigate().refresh();
        
// enter the username & password
        login("name","pass"); 
        logout();
      //  driver.quit(); 
    } 

 
    public static void hoverAndSelectSubMenu( WebDriver driver, String mainMenuOption, String subMenuOption) { 
         
 
        // Locate the main menu element by its text 
        WebElement mainMenu = driver.findElement(By.xpath("//a[text()='"+ mainMenuOption + "']")); 
        Actions actions = new Actions(driver); 
         
         
 
        actions.moveToElement(mainMenu).perform(); 
 
        WebElement subMenu = driver.findElement(By.xpath("//a[text()='"+ subMenuOption + "']")); 
        subMenu.click(); 
         
        System.out.println("Clicked on submenu: " + subMenuOption); 
    } 

       public static  void login(String username,String password)  {
    	   
    	   driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
    	   
    	 

      	 driver.findElement(By.xpath("//div[@class='user mr-3 d-none d-lg-flex']/descendant::span[@class='signin']")).click();

    	WebElement userid = driver.findElement(By.xpath("//input[@id='login-form-email']"));
    		   
    	WebElement  Pass = driver.findElement(By.xpath("//input[@id='login-form-password']"));
    	   
    		   
      		//  WebElement loginbutton = driver.findElement(By.xpath("//button[text()='Login']"));

	       userid.sendKeys(username);
	       Pass.sendKeys(password);
	    //   loginbutton.click();
	       
	}
       public static void logout() {      
    	   
    	 WebElement els = driver.findElement(By.xpath("//div[@class='user mr-3 d-none d-lg-flex']/descendant::span[@class='signin']"));
    	 
    	  Actions action = new Actions(driver);
    	   action.moveToElement(els).perform();
    	   
    	   driver.findElement(By.xpath("//div[@class='user mr-3 d-none d-lg-flex']/descendant::span[@class='signin']/descendant::a[text()='Logout']")).click();
    	   
       }
    	
    }
    



