package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class Sample_2ndCode {

	public WebDriver driver;
	@Test
	public void f() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","D:\\ChromeDriver\\chromedriver.exe");
		driver=new ChromeDriver();

		driver.get("https://sqliteonline.com/----DATABAse");

		Thread.sleep(5000);
		System.out.println("hello ajit its working");
	}




@AfterTest
public void tearDown()
{
	driver.quit();

}


}