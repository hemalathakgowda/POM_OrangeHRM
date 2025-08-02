package pomontutorialsninja;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pomdemo.Loginpage;

public class ActualTestCases1 {
	WebDriver driver;
	@BeforeClass
	void setup() {
		driver = new ChromeDriver();
		
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test
	void test1() {
		Loginpage1 pg = new Loginpage1(driver);
		pg.username("abfhb");
		pg.password("354614792");
		pg.login();
	}
	@AfterClass
	void teardown() {
		driver.close();
	}

}
