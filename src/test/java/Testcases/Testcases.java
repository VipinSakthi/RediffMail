package Testcases;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Driver.Driver;
import Pages.Login;
import Pages.NewUser;


public class Testcases {
	WebDriver driver;
	WebDriverWait wait;
	Login login;
	NewUser newuser;
	public static String countryselected;
	static Properties prop=new Properties();
	
	
	@BeforeClass
	public void setup() throws IOException {
		FileInputStream fis=new FileInputStream(".//src//main//resources//config.properties");
		prop.load(fis);
		Driver setup=new Driver();
		driver=setup.setup(prop.getProperty("browser"));
		driver.get(prop.getProperty("baseUrl"));
		driver.manage().window().maximize();
		login=new Login(driver);
		newuser =new NewUser(driver);
		wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		
		
	}
	
	@Test
	public void testCase1() throws Exception {
		login.clickNewUserLink();
		newuser.setName(prop.getProperty("name"));
		newuser.setMail(prop.getProperty("mailid"));
		newuser.setAvailability();
		newuser.setRadio();
		newuser.setPassword(prop.getProperty("password"));
		newuser.setCheckbox();
		newuser.setDate(prop.getProperty("date"));
		newuser.setMonth(prop.getProperty("month"));
		newuser.setYear(prop.getProperty("year"));
		newuser.displayCountries();
		String con = "India";
		Assert.assertEquals(con,prop.getProperty("country"));
		
	}
	@AfterClass
	public void tearDown() {
		driver.quit();
		
	}
}
