package Assertion;

	import org.openqa.selenium.*;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Assert;
	import org.testng.annotations.Test;
	import org.testng.asserts.SoftAssert;
	public class Assgnment4 {

		@Test
	    public void testFooterLinks() throws InterruptedException {

	        WebDriver driver =  new ChromeDriver();
	        SoftAssert soft = new SoftAssert();

	        driver.get("https://demowebshop.tricentis.com/");
	        driver.manage().window().maximize();

	        driver.findElement(By.linkText("Log in")).click();
	        driver.findElement(By.id("Email")).sendKeys("riyuroy24@gmail.com");
	        driver.findElement(By.id("Password")).sendKeys("riyu2440");
	        driver.findElement(By.cssSelector("input.login-button")).click();

        int count = driver.findElements(By.cssSelector("div.footer a")).size();

	        for (int i = 0; i < count; i++) {

	        	WebElement link = driver.findElements(By.cssSelector("div.footer a")).get(i);
	        	link.sendKeys(Keys.chord(Keys.CONTROL, Keys.ENTER));

	            Thread.sleep(1000);
	        }

        int windowCount = driver.getWindowHandles().size();

	        soft.assertTrue(windowCount > 1, "Tabs not opened");
	        
	        Assert.assertTrue(windowCount > 1);

	        driver.switchTo().window(driver.getWindowHandle());
	        driver.findElement(By.linkText("Log out")).click();

	        driver.close();

	        soft.assertAll();
	    }
	}


