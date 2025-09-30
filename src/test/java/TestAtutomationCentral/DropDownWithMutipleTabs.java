package TestAtutomationCentral;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownWithMutipleTabs {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = Base.createDriver();		
		try {
			
			driver.get("https://testautomationcentral.com/demo/dropdown.html");
			System.out.println("navigated to " + driver.getCurrentUrl());
			System.out.println("page title:" + driver.getTitle());
			Thread.sleep(2000);
			WebElement simpleDropdownButton = driver.findElement(By.xpath("//div[@id ='simple-dropdown']/select[1]") );
			Select select = new Select(simpleDropdownButton);
			
			List<WebElement> options = select.getOptions();
			System.out.println("total options: "+ options.size());
			
			for (WebElement option : options) {
				System.out.println("option: "+ option.getText()+ " (Value : " + option.getDomAttribute("value")+ ")" );
				if(option.getText().equals("Option 2")) {
					select.selectByContainsVisibleText("Option 2");
					System.out.println("selection succes");
					Thread.sleep(2000);
				}
			}
		}
		finally { driver.quit();}
			
		
			
		
		
		
//		WebElement styledDropdownButton = driver.findElement(By.xpath("//button [@data-target= 'styled-dropdown']") );
//		styledDropdownButton.click();

	}

}
