package pomdemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage1 {
	
	//Constructor
	
			WebDriver driver;
			
			Loginpage1(WebDriver driver)
			{
				this.driver=driver;
				PageFactory.initElements(driver, this);
			}
			
			@FindBy(xpath="//input[@name='username']") 
			WebElement user;
			
			@FindBy(name="password")
			WebElement pass;
			
			@FindBy(xpath="//button[@type='submit']")
			WebElement cl;
			
			//Action methods
			public void username(String un)
			{
				user.sendKeys(un);
			}
			
			public void password(String pw)
			{
				pass.sendKeys(pw);
			}
			
			public void clbtn()
			{
				cl.click();
			}



}
