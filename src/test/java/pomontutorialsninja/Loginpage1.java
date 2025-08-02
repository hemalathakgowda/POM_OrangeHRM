package pomontutorialsninja;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage1 {
	
	WebDriver driver;
	Loginpage1(WebDriver driver) {
		this.driver = driver;
	}
	
	By un = By.id("input-email");
	By pwd = By.id("input-password");
	By cl = By.xpath("//input[@value='Login']");
	
	public void username(String User) {
		driver.findElement(un).sendKeys(User);
	}
	
	public void password(String pass) {
		driver.findElement(pwd).sendKeys(pass);
	}
	
	public void login() {
		driver.findElement(cl).click();
	}

}
