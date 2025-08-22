package Amazon.Automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LaunchBrwoser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/login");
		driver.findElement(By.id("username")).sendKeys("tomsmith");
		driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
		WebElement submitButton = driver.findElement(By.className("radius"));
		submitButton.click();
		WebElement sucessElement = driver.findElement(By.id("flash"));
		String sucessMessage = sucessElement.getText();
		
		
		
		WebElement logoutButton = driver.findElement(By.cssSelector("icon-2x icon-signout"));
		
		
		
//		
		System.out.println(sucessMessage);
		logoutButton.click();
//		if(sucessMessage.equals("Welcome to the Secure Area. When you are done click logout below.")) {
//			System.out.println("sucess");
//		}else {
//			System.out.println("try again");
//		}
		driver.quit();
		
	}

}
