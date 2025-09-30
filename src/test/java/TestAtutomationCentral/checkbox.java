package TestAtutomationCentral;

import java.util.List;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class checkbox {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = null;
		try {
			driver = Base.createDriver();
			driver.get("https://testautomationcentral.com/demo/checkboxes.html");
			WebDriverWait wait  = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
			
			WebElement simpleCheckbox1 = wait.until(d-> d.findElement(By.xpath("//label[@class= 'simple-checkbox-container']/span[contains(text(),'Option 1')]"))); 
			
			WebElement simpleCheckbox2 = driver.findElement(By.xpath("//label[@class= 'simple-checkbox-container']/span[contains(text(),'Option 2')]") );
			WebElement simpleCheckbox3 = driver.findElement(By.xpath("//label[@class= 'simple-checkbox-container']/span[contains(text(),'Option 3')]") );
			WebElement styledCheckbox1 = driver.findElement(By.xpath("//label[@class= 'checkbox-container flex items-start']/span[contains(text(),'Styled Option 1')]") );
			WebElement styledCheckbox2 = driver.findElement(By.xpath("//label[@class= 'checkbox-container flex items-start']/span[contains(text(),'Styled Option 2')]") );
			WebElement styledCheckbox3 = driver.findElement(By.xpath("//label[@class= 'checkbox-container flex items-start']/span[contains(text(),'Styled Option 3')]") );
			
			simpleCheckbox1.click();
			styledCheckbox2.click();
			
			WebElement afterSCB1 = driver.findElement(By.xpath("//label[@class= 'simple-checkbox-container']/span[contains(text(),'Option 1')]/preceding-sibling::input"));
			WebElement afterStyCB2 = driver.findElement(By.xpath("//label[@class= 'checkbox-container flex items-start']/span[contains(text(),'Styled Option 2')]/preceding-sibling::input"));
			
			if(afterSCB1.isSelected() && afterStyCB2.isSelected() ) {
				System.out.println("both checkbox selected");
			}else {
				System.out.println("still need fix");
			}
			
			
		}finally { driver.quit();}
		

	}

}
