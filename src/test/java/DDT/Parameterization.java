package DDT;

import java.time.Duration;

public class Parameterization {
	public static WebDriver driver;	`
	

}
public void main(String browser) throws InterrutedException{
	if(browser.equalsIgnoreCase(browser)) {
		driver=new ChromeDriver();

	} 
	else if (browser.equalsIgnoreCase("edge")) {
		driver=new EdgeDriver();
		
	}
	else if (browser.equalsIgnoreCase("firefox")) {
		driver=new FirefoxDriver();
	}
driver.manage().window().maximize();
driver.manage().timesout().implicitlywait(Duration.ofSeconds(15));
driver.get("");
driver.findElement(By.className("ico-login")).click();
driver.findElement(By.id("Email")).sendKeys("borudeashlesha09@gamil.com");
driver.findElement(By.name(browser))
}