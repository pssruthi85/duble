package sruthy;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class dubleclick1 {
	WebDriver driver;
	@Before
	public void before() {
		driver =new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
	}
	 @Test
	 public void testone() {
	 WebElement right=driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
	 Actions act =new Actions(driver);
	 act.contextClick(right).perform();
	 driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[4]")).click();
	 Alert a = driver.switchTo().alert();
	 a.accept();
	 WebElement duble=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
	 act.doubleClick(duble).perform();
	 a.accept();
	 
	 
	 
	 
			 
	 
	 
	 
	 }

}
