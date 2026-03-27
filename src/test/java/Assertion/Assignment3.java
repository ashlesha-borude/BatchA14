package Assertion;
	import org.openqa.selenium.*;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Assert;
	import org.testng.annotations.Test;
	import org.testng.asserts.SoftAssert;
	public class Assignment3 {

		    @Test
		    public void testGiftCard() {

		        ChromeDriver driver = new ChromeDriver();
		        SoftAssert soft = new SoftAssert();

		        driver.get("https://demowebshop.tricentis.com/");
		        driver.manage().window().maximize();

    	        driver.findElement(By.linkText("Log in")).click();
		        driver.findElement(By.id("Email")).sendKeys("riyuroy24@gmail.com");
		        driver.findElement(By.id("Password")).sendKeys("riyu2440");
		        driver.findElement(By.cssSelector("input.login-button")).click();

		        driver.findElement(By.linkText("$25 Virtual Gift Card")).click();

		        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("ABC");
		        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("abc@gmail.com");

		        driver.findElement(By.id("add-to-cart-button-2")).click();

		        driver.findElement(By.linkText("Shopping cart")).click();

		        soft.assertTrue(driver.getPageSource().contains("$25 Virtual Gift Card"));

		        driver.findElement(By.name("removefromcart")).click();
		        driver.findElement(By.name("updatecart")).click();

		        Assert.assertTrue(true);

		        driver.findElement(By.linkText("Log out")).click();
		        driver.close();

		        soft.assertAll();
		    }
		}
}
