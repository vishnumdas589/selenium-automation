package TestAtutomationCentral;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PasswordStrength {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = Base.createDriver();
		try {
			String URL = "https://testautomationcentral.com/demo/password_strength_meter.html";
			driver.get(URL);
			System.out.println("accessing webpage" + URL);
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			String[] passwords = {"2345","vishnu3234","maadj@4n","Vishnu@#$859"};
			WebElement passwordField = wait.until(d -> d.findElement(By.xpath("//input[@id ='password-input']")));
			WebElement stregthMeter;
			WebElement passwordText;
			List<String> strongPass = new ArrayList();
			for (String password : passwords) {
				passwordField.sendKeys(password);
				System.out.println("testing password :" + password);
				stregthMeter = driver.findElement(By.xpath("//input[@id ='password-input']/following-sibling::div[1]"));
				passwordText = driver.findElement(By.xpath("//input[@id ='password-input']/following-sibling::div[2]"));
				System.out.println("--strenght of password is : "+ passwordText.getText());
				System.out.println("--responding color : "+ stregthMeter.getClass());
				System.out.println("--percentage : "+ stregthMeter.getAttribute("style"));
				if(passwordText.getText().equals("Strong")) {
					strongPass.add(password);
				}
				
				
				Thread.sleep(2000);
				passwordField.clear();				
			}
			
			
			System.out.println("status: Strong pass list" );
			if(strongPass.isEmpty()) {
				System.out.println("- nil");
			}else {
				for ( String x : strongPass) {
					System.out.println("- "+ x);
				}
			}
			
			Thread.sleep(2000);
		}finally { driver.quit();}

	}

}
