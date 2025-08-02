package pomdemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage1 {
	
	WebDriver driver;
	//Constructor
	Homepage1(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//p[@class='oxd-userdropdown-name']")
    WebElement drop;
	
	@FindBy(linkText = "Logout")
	WebElement cli;
	
	public void dropdown() {
		drop.click();
	}
	
	public void cl() {
		cli.click();
	}

}
