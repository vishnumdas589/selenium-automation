package Amazon.Automation;

import org.openqa.selenium.firefox.FirefoxDriver;

public class Alert {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		
		driver.quit();
	}

}
//https://github.com/vishnumdas589/selenium-automation