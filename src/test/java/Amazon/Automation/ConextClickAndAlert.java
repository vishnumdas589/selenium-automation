package Amazon.Automation;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class ConextClickAndAlert {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/context_menu");
		Actions action = new Actions(driver);
		WebElement dottedBox = driver.findElement(By.id("hot-spot"));
		action.contextClick(dottedBox).perform();
		Thread.sleep(2000);
		Alert alert = driver.switchTo().alert();
		alert.accept();
		driver.quit();
		
		

	}

}
