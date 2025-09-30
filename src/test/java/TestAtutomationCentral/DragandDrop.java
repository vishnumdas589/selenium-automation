package TestAtutomationCentral;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DragandDrop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = Base.createDriver();
		try {
			driver.get("https://testautomationcentral.com/demo/drag_and_drop.html");
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			WebElement draggable = wait.until(d -> d.findElement(By.id("draggable")));
			WebElement dropable = driver.findElement(By.id("droppable"));
			WebElement validation = driver.findElement(By.xpath("//p[@id='drop-message']"));
			Actions action = new Actions(driver);
			action.dragAndDrop(draggable, dropable).perform();
			
			System.out.println("status: " + validation.getText());
			Thread.sleep(2000);
		}finally { driver.quit();}
	}

}
