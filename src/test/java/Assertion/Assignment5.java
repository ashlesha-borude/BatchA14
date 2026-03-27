package Assertion;

	import org.openqa.selenium.*;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Assert;
	import org.testng.annotations.Test;
	import org.testng.asserts.SoftAssert;


	public class Assignment5 {S

		 @Test
		    public void testAllGiftCards() {

		        ChromeDriver driver = new ChromeDriver();
		        SoftAssert soft = new SoftAssert();

		        driver.get("https://demowebshop.tricentis.com/");
		        driver.manage().window().maximize();

		        driver.findElement(By.linkText("Log in")).click();
		        driver.findElement(By.id("Email")).sendKeys("test123@gmail.com");
		        driver.findElement(By.id("Password")).sendKeys("123456");
		        driver.findElement(By.cssSelector("input.login-button")).click();

		        driver.findElement(By.linkText("Gift Cards")).click();

		        int count = driver.findElements(By.cssSelector("input[value='Add to cart']")).size();

		        for (int i = 0; i < count; i++) {
		            driver.findElements(By.cssSelector("input[value='Add to cart']")).get(i).click();
		        }

		        driver.findElement(By.linkText("Shopping cart")).click();

		        int cartCount = driver.findElements(By.name("removefromcart")).size();

		        soft.assertEquals(cartCount, count, "Not all gift cards added");
		        Assert.assertEquals(cartCount, count);

		        for (int i = 0; i < cartCount; i++) {
		            driver.findElements(By.name("removefromcart")).get(i).click();
		        }

		        driver.findElement(By.name("updatecart")).click();

		        boolean isEmpty = driver.getPageSource().contains("Your Shopping Cart is empty!");

		        soft.assertTrue(isEmpty, "Cart not empty");
		        Assert.assertTrue(isEmpty);

		        driver.findElement(By.linkText("Log out")).click();
		        driver.close();

		        soft.assertAll();
		    }
	}


