package TestAtutomationCentral;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Downloads {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = Base.createDriver();	
		try {
			String URL = "https://testautomationcentral.com/demo/slider_controls.html";
			driver.get(URL);
			System.out.println("accessing webpage" + URL);
			
			Actions action = new Actions(driver);
			
			WebElement sliderElement = driver.findElement(By.xpath("//div[@id= 'slider']"));
			WebElement passwordText;
			action.clickAndHold(sliderElement).moveByOffset(300, 0).release().perform();
			
							
			Thread.sleep(2000);
								
			}
			
			
			finally { driver.quit();}


	
	}
}
