package Assertion;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Assignment1 {
	    @Test
	    public void testRadioButtons() {

	    	WebDriver driver = new ChromeDriver();
	        SoftAssert soft = new SoftAssert();

	        driver.get("https://demowebshop.tricentis.com/");
	        driver.manage().window().maximize();

	        driver.findElement(By.linkText("Log in")).click();
	        driver.findElement(By.id("Email")).sendKeys("riyuroy24@gmail.com");
	        driver.findElement(By.id("Password")).sendKeys("riyu2440");
	        driver.findElement(By.cssSelector("input.login-button")).click();

	        WebElement excellent = driver.findElement(By.id("pollanswers-1"));
	        WebElement good = driver.findElement(By.id("pollanswers-2"));
	        WebElement poor = driver.findElement(By.id("pollanswers-3"));
	        WebElement veryBad = driver.findElement(By.id("pollanswers-4"));

	        excellent.click();
	        soft.assertTrue(excellent.isSelected());

	        good.click();
	        soft.assertTrue(good.isSelected());

	        poor.click();
	        soft.assertTrue(poor.isSelected());

	        veryBad.click();
	        soft.assertTrue(veryBad.isSelected());

	        Assert.assertTrue(veryBad.isSelected());

	        driver.findElement(By.linkText("Log out")).click();

	        driver.close();
	        soft.assertAll();
	    }
	}