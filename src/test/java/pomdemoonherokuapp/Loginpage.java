package pomdemoonherokuapp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {
	
	WebDriver driver;
	Loginpage(WebDriver driver) {
		this.driver = driver;
	}
	
	By un = By.name("username");
	By pwd = By.name("password");
	By cl = By.xpath("//i[@class='fa fa-2x fa-sign-in']");
	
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
