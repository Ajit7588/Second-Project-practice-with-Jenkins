package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SampleTest {
  @Test
  public void fun() throws InterruptedException
  {
	  System.setProperty("webdriver.chrome.driver","D:\\ChromeDriver\\chromedriver.exe");
	  WebDriver driver=new ChromeDriver();
	  
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  
	  Thread.sleep(5000);
	  System.out.println("hello ajit its working");
  }
}
