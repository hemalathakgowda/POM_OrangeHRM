package pomdemoonherokuapp;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pomdemo.Loginpage;

public class ActualTestCase {
	WebDriver driver;
	@BeforeClass
	void setup() {
		driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/login");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test
	void test1() {
		Loginpage pg = new Loginpage(driver);
		pg.username("Admin");
		pg.password("Admin1234");
		pg.login();
	}
	@AfterClass
	void teardown() {
		driver.close();
	}

}
