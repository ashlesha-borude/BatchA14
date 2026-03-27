package Assertion;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class HardAssert {
@Test
public void main() throws InterruptedException{
	String expected_url="https://demowebshope.tricents.con";
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlywait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(1000);
	String actual_url=driver.getCurrenturl();
	assertEquals(actual_url,expected_url);
	System.out.println("iam in dws");
	WebElement excellent = driver.findElement(By.id("pallanswer-1"));
	excellent.click();
	
	assertFalse(excellent.isSelected(),"Excellent radio button is selector");
	System.out.println("Excellent radio button is not selected")
}
}
