package Listerner;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DashBord {
	@Test(priority=0)
	
	public void main1() {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)); 
		driver.get("https://www.chennaisuperkings.com/");
		driver.close();
		System.out.println("Iam main1");
	}

}
