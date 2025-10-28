package sruthy;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class action {
	WebDriver driver;
	@Before
	public void before() {
		driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/?m=1");
		
	}
	@Test
	public void testone() {
		WebElement fname=driver.findElement(By.id("name"));
	    fname.sendKeys("abcd");
	    WebElement sname=driver.findElement(By.id("email"));
	    
	    Actions act= new Actions(driver);
	    act.keyDown(fname,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
	    act.keyDown(fname,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
	    act.keyDown(sname,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
	    act.build().perform();


	    
	    
	}

}
