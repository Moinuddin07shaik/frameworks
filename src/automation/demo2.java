package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class demo2 {
	
	
	public static String signInLink = "https://zzqi-012.dx.commercecloud.salesforce.com/on/demandware.store/Sites-RefArch-Site/en_US/Login-Show"; 
    
    public static String wishListLink = "https://zzqi-012.dx.commercecloud.salesforce.com/on/demandware.store/Sites-RefArch-Site/en_US/Wishlist-Show"; 
 
    private static WebDriver driver; 
 
    public static void main(String[] args) throws InterruptedException { 
       
        driver = new ChromeDriver(); 
 
        // Open the website 
        driver.get("https://zzqi-012.dx.commercecloud.salesforce.com/on/demandware.store/Sites-RefArch-Site/en_US"); 
        driver.manage().window().maximize(); 
        Thread.sleep(2000); 
 
        // Hover and click on the submenu ("Women", "Clothing") 
        hoverAndSelectSubMenu(driver, "Women", "Clothing"); 
        Thread.sleep(3000); 
 
        // Verify sign-in button and click 
        verifySignInButtonAndClick(driver); 
        Thread.sleep(2000); 
 
        // Verify wishList Link button and click 
        verifyWishListButtonAndClick(driver); 
        Thread.sleep(2000); 
 
        //enter the username and password 
        loginwithcredentials(driver); 
        Thread.sleep(2000); 
       // logout();
        // Quit the browser 
      //  driver.quit(); 
    } 
 
    // Method to hover and select a submenu 
    public static void hoverAndSelectSubMenu(WebDriver driver, String mainMenuOption, String subMenuOption) { 
        
        WebElement mainMenu = driver.findElement(By.xpath("//a[text()='" + mainMenuOption + "']")); 
        Actions actions = new Actions(driver); 
 
        actions.moveToElement(mainMenu).perform(); 
 
 
        WebElement subMenu = driver.findElement(By.xpath("//a[text()='" + subMenuOption + "']")); 
        subMenu.click(); 
 
        System.out.println("Clicked on submenu: " + subMenuOption); 
    } 
 
    
    public static void verifySignInButtonAndClick(WebDriver driver) { 
     
        WebElement signInButton = driver.findElement(By.xpath("(//span[@class='signin']//a)[1]")); 
        String signInButtonHref = signInButton.getAttribute("href"); 
        if (signInButtonHref.equals(signInLink)) { 
            System.out.println("Sign-in button href matches the expected link."); 
            signInButton.click();  
 
             
            if (driver.getCurrentUrl().equals(signInLink)) { 
                System.out.println("Successfully navigated to the sign-in page."); 
            } else { 
                System.out.println("Failed to navigate to the sign-in page."); 
            } 
        } 
    } 
    public static  void verifyWishListButtonAndClick(WebDriver driver) { 
        WebElement wishListButton = driver.findElement(By.xpath("(//div[contains(@class, 'wishlist')]//a)[1]")); 
        String  wishListButtonHref =  wishListButton.getAttribute("href"); 
        if (wishListButtonHref.equals(wishListLink)) { 
            System.out.println("wishList button href matches the expected link."); 
            wishListButton.click();  
 
             
            if (driver.getCurrentUrl().equals(wishListLink)) { 
                System.out.println("Successfully navigated to the wishList Link."); 
            } else { 
                System.out.println("Failed to navigate to the wishList page."); 
            } 
        } 
    } 
    public static void loginwithcredentials(WebDriver driver) throws InterruptedException{ 
    	
        WebElement loginid = driver.findElement(By.xpath("(//input[@id='login-form-email'])")); 
        WebElement password = driver.findElement(By.xpath("(//input[@id='login-form-password'])")); 
        WebElement loginbutton = driver.findElement(By.xpath("(//button[text()='Login'])")); 
        
        loginid.sendKeys("shinyredapaka2002@gmail.com"); 
        password.sendKeys("Shiny@2002"); 
        JavascriptExecutor j = (JavascriptExecutor)driver;
        j.executeScript("window.scrollBy(0,300)");
     	Thread.sleep(3000);
        loginbutton.click(); 
       
    } 
    public static void logout() {      
 	   
   	 WebElement els = driver.findElement(By.xpath("//div[@class='user mr-3 d-none d-lg-flex']/descendant::span[@class='signin']"));
   	 
   	  Actions action = new Actions(driver);
   	   action.moveToElement(els).perform();
   	   
   	   driver.findElement(By.xpath("//div[@class='user mr-3 d-none d-lg-flex']/descendant::span[@class='signin']/descendant::a[text()='Logout']")).click();
   
}}


