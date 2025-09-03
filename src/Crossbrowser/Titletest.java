package Crossbrowser;

import org.testng.annotations.Test;

public class Titletest extends baseclass {
	
	   @Test
	    public void testLoginPageTitle() {
	        String actualTitle = driver.getTitle();
	        System.out.println(actualTitle);

}
}