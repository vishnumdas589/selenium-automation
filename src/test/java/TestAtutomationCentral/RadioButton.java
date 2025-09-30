package TestAtutomationCentral;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class RadioButton {
	public static void main(String[] args) throws InterruptedException {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://testautomationcentral.com/demo/radiobuttons.html");
		WebElement simpleCheckbox1 = driver.findElement(By.xpath("//input[@class= 'form-radio text-red-600']") );
		if(!simpleCheckbox1.isSelected()) {
			simpleCheckbox1.click();
		}
		if(simpleCheckbox1.isSelected()) {
			System.out.println("succesfully selected");
		}

		
		
		Thread.sleep(2000);
		driver.quit();

	}

}
