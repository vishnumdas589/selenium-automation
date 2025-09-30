package TestAtutomationCentral;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class tags {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = Base.createDriver();		
		try {
			String URL = "https://testautomationcentral.com/demo/tags_input.html";
			driver.get(URL);
			System.out.println("opened window with url- " + URL);
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
//			wait.until(ExpectedConditions.elementToBeClickable((By.xpath("//input[@id=\"tags-input\"]"))));
			WebElement tag  = driver.findElement((By.xpath("//input[@id=\"tags-input\"]")));
			String[] tagsList =  {"vishnu", "arjun", "raj"};
			for (String name : tagsList) {
				tag.sendKeys(name);
				tag.sendKeys(Keys.ENTER);
				System.out.println("tag entered = "+ name);
				Thread.sleep(2000);
				
			}
			List<WebElement> addedTags= driver.findElements(By.xpath("//ul[@id=\"tags-list\"]/li"));
			if(tagsList.length == addedTags.size()) {
				System.out.println("all the tags are added successfully");
			}else {
				System.out.println("missed out on adding some tags");
			}
			int counter = 0;
			for (WebElement x : addedTags) {
				
				if(counter < 3) {
					System.out.println("removing... "+ x.getText());
					x.click();
					Thread.sleep(1000);
					counter++;
				}
			}
			addedTags= driver.findElements(By.xpath("//ul[@id=\"tags-list\"]/li"));
			System.out.println("is all tags removed? -"+addedTags.isEmpty());			
		}
		finally { 
			System.out.println("---closing the window---");
			driver.quit();}

	}

}
