package test;

import java.net.SocketException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class SampleTest {

	public WebDriver driver;
	@Test
	public void fun() throws Exception
	{
		System.setProperty("webdriver.chrome.driver","D:\\ChromeDriver\\chromedriver.exe");
		driver=new ChromeDriver();

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		Thread.sleep(5000);
		System.out.println("hello ajit its working");
	}

	@AfterTest
	public void tearDown()
	{
		driver.quit();

	}

}
