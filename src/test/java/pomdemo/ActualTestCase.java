package pomdemo;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ActualTestCase {
	WebDriver driver;
	@BeforeClass
	void setup() {
		driver = new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test
	void test1() {
		/*Loginpage pg = new Loginpage(driver);
		pg.username("Admin");
		pg.password("admin123");
		pg.login();
		*/
		Loginpage1 pg = new Loginpage1(driver);
		pg.username("Admin");
		pg.password("admin123");
		pg.clbtn();
	}
	@Test
	void test2() {
		/*Homepage pg1 = new Homepage(driver);
		pg1.dropdown();
		pg1.cl();*/
		
		Homepage1 pg1 = new Homepage1(driver);
		pg1.dropdown();
		pg1.cl();
	}
	@AfterClass
	void teardown() {
		driver.close();
	}

}
