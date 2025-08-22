package Amazon.Automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CheckBoxTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirefoxDriver driver = new FirefoxDriver(); 
		driver.get("https://the-internet.herokuapp.com/checkboxes");
		
		WebElement checkbox1 = driver.findElement(By.xpath("//form[@id =\"checkboxes\"]//input[1]"));
		WebElement checkbox2 = driver.findElement(By.xpath("//form[@id =\"checkboxes\"]//input[2]"));
		
		if(checkbox1.getAttribute("checked") == null ) {
			checkbox1.click();
		}
		
//		List<WebElement> checkboxes = (List<WebElement>) driver.findElement(By.xpath("//form[@id =\"checkboxes\"]//input"));
//		for(WebElement x : checkboxes) {
//			x.click();
//		}
		driver.quit();
		

	}

}
