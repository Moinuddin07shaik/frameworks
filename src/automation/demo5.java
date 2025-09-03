package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class demo5 {
	
	  private static WebDriver driver;
	  
	    public static void main(String[] args) throws InterruptedException {
	        driver = new ChromeDriver();
	 
	        // Open the website
	        driver.get("https://zzqi-012.dx.commercecloud.salesforce.com/on/demandware.store/Sites-RefArch-Site/en_US");
	        driver.manage().window().maximize();
	        Thread.sleep(2000);
	 
	   
	 
	         hoverAndSelectSubMenu(driver, "Women", "Clothing");
	         Thread.sleep(3000);
	 
	        verifySignInButtonAndClick(driver);
	        Thread.sleep(2000);
	 
	        verifyWishListButtonAndClick(driver);
	        Thread.sleep(2000);
	 
	         goBackToSignInPage(driver);
	         Thread.sleep(2000);
	 
	        loginWithCredentials(driver);
	        Thread.sleep(2000);
	 
	        clickAndLogout(driver);
	        Thread.sleep(2000);
	 
	        verifySearchFunctionality("mens");
	        Thread.sleep(2000);
	 
	        verifyGiftCardLink(driver);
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
	 
	        clickonproduct(driver);
	        Thread.sleep(3000);
	 
	        clickonwishlist(driver);
	        Thread.sleep(3000);
	 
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
	       
	 
	        clickonviewcart(driver);
	        Thread.sleep(2000);
	 
	        clickoncheckout(driver);
	        Thread.sleep(2000);                
	               
	    driver.quit();
	                    }
	                    public static void hoverAndSelectSubMenu(WebDriver driver, String mainMenuOption, String subMenuOption) {
	                        WebElement mainMenu = driver.findElement(By.xpath("//a[text()='" + mainMenuOption + "']"));
	                        Actions actions = new Actions(driver);
	                        actions.moveToElement(mainMenu).perform();
	                        WebElement subMenu = driver.findElement(By.xpath("//a[text()='" + subMenuOption + "']"));
	                        subMenu.click();
	                        System.out.println("Clicked on submenu: " + subMenuOption);
	                    }
	               
	               
	                    public static void verifySignInButtonAndClick(WebDriver driver) throws InterruptedException {
	                        WebElement signInButton = driver.findElement(By.xpath("(//span[@class='signin']//a)[1]"));
	                            Thread.sleep(1000);
	                            
	                            boolean actualvalue = signInButton.isEnabled();
	                            
	                            if(actualvalue) {
	                            	System.out.println("Signin Button is Enabled");
	                            }
	                            else {
	                            	System.out.println("Signin Button is Disabled");
	                            }
	                            signInButton.click();

	                       
	                    }
	                    public static void verifyWishListButtonAndClick(WebDriver driver) throws InterruptedException {
	                        WebElement wishListButton = driver.findElement(By.xpath("(//div[contains(@class, 'wishlist')]//a)[1]"));
	                        boolean actualvalue = wishListButton.isEnabled();
                            
                            if(actualvalue) {
                            	System.out.println("WisList Button is Enabled");
                            }
                            else {
                            	System.out.println("WisList Button is Disabled");
	                        	                           
	                        }
                            
	                        Thread.sleep(1000);
	                        wishListButton.click();
	                    }
	           
	                     public static void goBackToSignInPage(WebDriver driver) throws InterruptedException {
	                        WebElement signInButton = driver.findElement(By.xpath("(//span[@class='signin']//a)[1]"));
	                        signInButton.click();
	                     Thread.sleep(1000);
	                   
	                     }
	               
	                    public static void loginWithCredentials(WebDriver driver) throws InterruptedException {
	                        WebElement loginid = driver.findElement(By.xpath("(//input[@id='login-form-email'])"));
	                        WebElement password = driver.findElement(By.xpath("(//input[@id='login-form-password'])"));
	                        WebElement loginbutton = driver.findElement(By.xpath("(//button[text()='Login'])"));
	                        loginid.sendKeys("shinyredapaka2002@gmail.com");
	                        password.sendKeys("Shiny@2002");
	                        JavascriptExecutor j = (JavascriptExecutor)driver;
	                        j.executeScript("window.scrollBy(0,300)");
	                     	Thread.sleep(3000);
	                        loginbutton.click();
	                        Thread.sleep(3000);
	                         String actualvalue ="DASHBOARD";
	                      String Dashboard = driver.findElement(By.xpath("//h1[@class=\"page-title\"]")).getText();
	                      System.out.println(Dashboard);
	                      
	                      if(actualvalue.contains(Dashboard)) {
	                   	   
	                   	   System.out.println("Sucessfully Login");
	                      }
	                      else {
	                   	   System.out.println("Login other page");
	                   	   }
	                         
	 
	                    }
	               
	                    public static void clickAndLogout(WebDriver driver) {
	                        WebElement shinyElement = driver.findElement(By.xpath("(//span[@class='registered-user-message dropdown-toggle'])[1]"));
	                        Actions actions = new Actions(driver);
	                        actions.moveToElement(shinyElement).perform();
	                        WebElement logoutButton = driver.findElement(By.xpath("//ul/li[3]//a[text()='Logout']"));
	                        logoutButton.click();
	                    }
	                    public static void verifySearchFunctionality(String text) throws InterruptedException{
	                      WebElement searchBar = driver.findElement(By.xpath("//form[@role='search']/input[@type='text']"));
	                      searchBar.sendKeys(text);
	                      Thread.sleep(3000);
	                      searchBar.clear();
	                      Thread.sleep(3000);
	                   
	            }
	            public static void verifyGiftCardLink(WebDriver driver) throws InterruptedException {
	                WebElement  verifyGiftCard = driver.findElement(By.xpath("(//a[@class='nav-link text-uppercase font-weight-bold d-none d-sm-block'])[1]"));
	                verifyGiftCard.click();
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
	                WebElement selectedSize = driver.findElement(By.xpath("//div[@id='size-1']//span[@class='text-center  '][1]"));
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
	                WebElement hoveronquickshop = driver.findElement(By.xpath("(//img[@class='tile-image'])[1]"));
	                Actions actions = new Actions(driver);
	                actions.moveToElement(hoveronquickshop).perform();
	                WebElement quickshop = driver.findElement(By.xpath("(//a[@title='Quick Shop'])[1]"));
	                Thread.sleep(3000);
	                quickshop.click();
	                WebElement quickshopclick = driver.findElement(By.xpath("(//button[@class='close pull-right' and@data-dismiss='modal'])[2]"));
	                Thread.sleep(3000);
	                quickshopclick.click();
	   
	            }
	           public static void clickonproduct(WebDriver driver) throws  InterruptedException{
	            WebElement clickproduct = driver.findElement(By.xpath("(//a[@href=\"/s/RefArch/ruffle-front-wrap-a-line-dress/25503603M.html?lang=en_US\"])[2]"));
	            clickproduct.click();
	           }
	           public static void clickonwishlist(WebDriver driver) throws  InterruptedException{
	            WebElement wishlist = driver.findElement(By.xpath("(//a[@href=\"https://zzqi-012.dx.commercecloud.salesforce.com/on/demandware.store/Sites-RefArch-Site/en_US/Wishlist-Show\"])[1]"));
	            wishlist.click();
	           }
	           public static void clickonviewcart(WebDriver driver) throws  InterruptedException{
	            WebElement viewcart = driver.findElement(By.xpath("(//a[@class='btn  btn-block checkout-btn btn-outline-primary ' ])[1]"));
	            viewcart.click();
	        }
	        public static void clickoncheckout(WebDriver driver) throws  InterruptedException{
	            WebElement checkout = driver.findElement(By.xpath("(//a[contains(@class, 'btn btn-primary btn-block checkout-btn ')])[1]"));
	            checkout.click();
	        }
	       
	    }
	 
