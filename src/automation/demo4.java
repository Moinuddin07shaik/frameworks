package automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class demo4 {
	public static String signInLink = "https://zzqi-012.dx.commercecloud.salesforce.com/on/demandware.store/Sites-RefArch-Site/en_US/Login-Show"; 
    public static String wishListLink = "https://zzqi-012.dx.commercecloud.salesforce.com/on/demandware.store/Sites-RefArch-Site/en_US/Wishlist-Show"; 
    public static String giftCardLink = "https://zzqi-012.dx.commercecloud.salesforce.com/s/RefArch/giftcertpurchase?lang=en_US"; 
  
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
  
        // Navigate to the wishlist page and perform actions (without automating login) 
         verifyWishListButtonAndClick(driver); 
         Thread.sleep(2000); 
  
        // After performing actions on the wishlist, go back to the sign-in page 
         goBackToSignInPage(driver); 
         Thread.sleep(2000); 
  
        // Now, automate the login credentials (only on the sign-in page) 
         loginWithCredentials(driver); 
         Thread.sleep(2000); 
  
         clickAndLogout(driver); 
         Thread.sleep(2000); 
  
         verifySearchFunctionality("mens"); 
         Thread.sleep(2000); 
  
         verifyGiftCardLink(driver, giftCardLink); 
         Thread.sleep(2000); 
  
         hoverAndSelectDresses(driver); 
         Thread.sleep(3000); 
  
         addToBag(driver); 
         Thread.sleep(2000); 
  
         selectSize(driver); 
         Thread.sleep(2000); 
  
        addToCart(driver); 
         Thread.sleep(6000); 
  
         clickMiniCart( driver); 
         Thread.sleep(2000); 
        
        
        hoverAndSelectDresses(driver); 
        Thread.sleep(3000); 
  
        verifySortByFunctionality(driver); 
        Thread.sleep(3000); 
  
        applyColorFilter(driver); 
        Thread.sleep(3000); 
  
        resetColorFilter(driver); 
        Thread.sleep(3000); 
  
        addToWishlist(driver); 
        Thread.sleep(3000); 
  
        clickAndVerifyQuickshop(driver); 
                Thread.sleep(3000); 
                
                        
           //     driver.quit(); 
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
                
                    // Verify sign-in button and click 
                    public static void verifySignInButtonAndClick(WebDriver driver) {
WebElement signInButton = driver.findElement(By.xpath("(//span[@class='signin']//a)[1]")); 
                        String signInButtonHref = signInButton.getAttribute("href"); 
                        if (signInButtonHref.equals(signInLink)) { 
                            System.out.println("Sign-in button href matches the expected link."); 
                            signInButton.click(); 
                
                            // Wait until the sign-in page is loaded 
                            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Updated wait method 
                            wait.until(ExpectedConditions.urlToBe(signInLink)); 
                            System.out.println("Successfully navigated to the sign-in page."); 
                        } 
                    } 
                
                    // Method to verify wishlist button and click (without automating login here) 
                    public static void verifyWishListButtonAndClick(WebDriver driver) { 
                        WebElement wishListButton = driver.findElement(By.xpath("(//div[contains(@class, 'wishlist')]//a)[1]")); 
                        String wishListButtonHref = wishListButton.getAttribute("href"); 
                
                        // Check if the wishlist button href matches the expected link 
                        if (wishListButtonHref.equals(wishListLink)) { 
                            System.out.println("WishList button href matches the expected link."); 
                            wishListButton.click(); 
                
                            // Wait until the wishlist page is loaded 
                            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Updated wait method 
                            wait.until(ExpectedConditions.urlToBe(wishListLink)); 
                            System.out.println("Successfully navigated to the wishList page."); 
                        } 
                    } 
                
                    // Method to navigate back to the sign-in page 
                    public static void goBackToSignInPage(WebDriver driver) { 
                        // Navigate back to the sign-in page directly using the URL 
                        driver.get(signInLink); 
                
                        // Wait for the sign-in page to load 
                        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Updated wait method 
                        wait.until(ExpectedConditions.urlToBe(signInLink)); 
                        System.out.println("Navigated back to the sign-in page."); 
                    } 
                
                    // Method to login with credentials (only called on the sign-in page) 
                    public static void loginWithCredentials(WebDriver driver) throws InterruptedException { 
                        // Locate the login form elements 
                        WebElement loginid = driver.findElement(By.xpath("(//input[@id='login-form-email'])")); 
                        WebElement password = driver.findElement(By.xpath("(//input[@id='login-form-password'])")); 
                        
                        WebElement loginbutton = driver.findElement(By.xpath("(//button[text()='Login'])")); 
                
                        // Send the login credentials 
                        loginid.sendKeys("shinyredapaka2002@gmail.com"); 
                        password.sendKeys("Shiny@2002"); 
                        JavascriptExecutor j = (JavascriptExecutor)driver;
                        j.executeScript("window.scrollBy(0,300)");
                     	Thread.sleep(3000);
                        loginbutton.click(); 
                
                        // Wait for the login to be successful 
                        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
                        wait.until(ExpectedConditions.urlContains("Account")); 
                        System.out.println("Successfully logged in."); 
                    } 
                
                    public static void clickAndLogout(WebDriver driver) { 
                        // Locate the "Shiny" element (assumed to be the profile name)
WebElement shinyElement = driver.findElement(By.xpath("(//span[@class='registered-user-message dropdown-toggle'])[1]")); 
                    
                        // Hover over the "Shiny" profile name to reveal the dropdown 
                        Actions actions = new Actions(driver); 
                        actions.moveToElement(shinyElement).perform(); 
                        System.out.println("Hovered over the 'Shiny' profile."); 
                    
                      
                    
                        // Click on the "Logout" link in the dropdown 
                        WebElement logoutButton = driver.findElement(By.xpath("//ul/li[3]//a[text()='Logout']")); 
                        logoutButton.click(); 
                        System.out.println("Clicked on Logout."); 
                    } 
                    public static void verifySearchFunctionality(String text) throws InterruptedException{ 
                      WebElement searchBar = driver.findElement(By.xpath("//form[@role='search']/input[@type='text']")); 
                      searchBar.sendKeys(text); 
                      Thread.sleep(3000); 
                      searchBar.clear(); 
                    //   driver.navigate().refresh(); 
                    //    Thread.sleep(3000); 
            } 
            public static void verifyGiftCardLink(WebDriver driver, String giftCardLink) { 
                WebElement element = driver.findElement(By.xpath("//a[text()='Gift Certificates']")); 
                
                // Get the href attribute of the element 
                String link = element.getAttribute("href"); 
                
                // Check if the href matches the expected giftCardLink 
                if (link.equals(giftCardLink)) { 
                    System.out.println("Gift Certificate link is correct: " + link); 
                    
                    // Click on the link using JavascriptExecutor 
                    JavascriptExecutor js = (JavascriptExecutor) driver; 
                    js.executeScript("arguments[0].click();", element); 
                    System.out.println("Clicked on the Gift Certificates link."); 
                } else { 
                    System.out.println("The link does not match the expected giftCardLink."); 
                } 
            } 
            public static void hoverAndSelectDresses(WebDriver driver) throws InterruptedException { 
                WebElement womenMenu = driver.findElement(By.xpath("(//a[text()='Women'])[1]")); 
                Actions actions = new Actions(driver); 
                actions.moveToElement(womenMenu).perform(); 
        
                WebElement dressesMenu = driver.findElement(By.xpath("//a[text()='Dresses']")); 
                dressesMenu.click(); 
            } 
            public static void addToBag(WebDriver driver) throws InterruptedException { 
                WebElement imageElement = driver.findElement(By.xpath("(//img[@class='tile-image'])[1]")); 
                imageElement.click(); 
            } 
            public static void selectSize(WebDriver driver) throws InterruptedException{ 
                WebElement selectedSize = driver.findElement(By.xpath("//span[@data-value='https://zzqi-012.dx.commercecloud.salesforce.com/on/demandware.store/Sites-RefArch-Site/en_US/Product-Variation?dwvar_25696638M_color=JJ493XX&dwvar_25696638M_size=004&pid=25696638M&quantity=1']")); 
                selectedSize.click(); 
                Thread.sleep(2000); 
               } 
               public static void addToCart(WebDriver driver) throws InterruptedException{ 
            	   
            	   JavascriptExecutor j = (JavascriptExecutor)driver;
                   j.executeScript("window.scrollBy(0,300)");
                	Thread.sleep(3000);
            	   
                WebElement addToCartButton = driver.findElement(By.xpath("//div[@class='pdp-checkout-button d-flex mb-3']")); 
                addToCartButton.click(); 
               } 
              
               public static void clickMiniCart(WebDriver driver) throws InterruptedException { 
                WebElement miniCartButton = driver.findElement(By.xpath("//div[@class='minicart-total']")); 
                miniCartButton.click();
} 
            public static void verifySortByFunctionality(WebDriver driver) throws InterruptedException { 
                WebElement sortByDropdown = driver.findElement(By.xpath("//select[@class='custom-select']")); 
                JavascriptExecutor jsExecutor = (JavascriptExecutor) driver; 
                sortByDropdown.click(); 
                Actions actions = new Actions(driver); 
                actions.sendKeys(org.openqa.selenium.Keys.DOWN).perform(); 
                Thread.sleep(500); 
                actions.sendKeys(org.openqa.selenium.Keys.DOWN).perform(); 
                Thread.sleep(500); 
                actions.sendKeys(org.openqa.selenium.Keys.ENTER).perform(); 
                Thread.sleep(2000); 
                jsExecutor.executeScript("window.scrollBy(0, 250);"); 
            
            } 
            public static void applyColorFilter(WebDriver driver) throws InterruptedException { 
                WebElement blackColorOption = driver.findElement(By.xpath("//abbr[@title='Black']")); 
                blackColorOption.click(); 
            } 
            public static void resetColorFilter(WebDriver driver) throws InterruptedException{ 
                WebElement reset = driver.findElement(By.xpath("//button[@class='reset btn p-0']")); 
                reset.click(); 
            } 
            public static void addToWishlist(WebDriver driver) throws InterruptedException { 
                WebElement addToWishlistButton = driver.findElement(By.xpath("(//a[contains(@data-addtowishlist, 'Wishlist-AddProduct')])[1]")); 
                addToWishlistButton.click(); 
            } 
            public static void clickAndVerifyQuickshop(WebDriver driver) throws InterruptedException{ 
            	
            	 WebElement hoveronquickshop = driver.findElement(By.xpath("(//div[@class=\"image-container\"]/descendant::span[@class=\"fa-stack fa-lg\"][1])[1]"));
                 Actions actions = new Actions(driver);
                 actions.moveToElement(hoveronquickshop).perform(); 
                  Thread.sleep(2000);
                  driver.findElement(By.xpath("(//div[@class=\"d-flex flex-row\"]/descendant::a[@title=\"Quick Shop\"][1])[1]")).click();
  
            } 
        }

	
	
	
	
	

