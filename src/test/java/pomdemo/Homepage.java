package pomdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Homepage {
	
	WebDriver driver;
	//Constructor
	Homepage(WebDriver driver) {
		this.driver = driver;
	}
	
	By drop = By.xpath("//p[@class='oxd-userdropdown-name']");
	By cli = By.linkText("Logout");
	
	public void dropdown() {
		driver.findElement(drop).click();
	}
	
	public void cl() {
		driver.findElement(cli).click();
	}

}
