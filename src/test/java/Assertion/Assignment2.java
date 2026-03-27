package Assertion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import DDT.WebDriver;
	public class Assignment2 {
		 @Test
		    public void testDownloadCart() {

		        WebDriver driver = new WebDriver();
		        WebDriver wait = new WebDriver();
		        SoftAssert soft = new SoftAssert();

		        driver.get("https://demowebshop.tricentis.com/");
		        driver.manage().window().maximize();

		        driver.findElement(By.linkText("Log in")).click();
		        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Email")));

		        driver.findElement(By.id("Email")).sendKeys("riyuroy24@gmail.com");
		        driver.findElement(By.id("Password")).sendKeys("riyu2440");
		        driver.findElement(By.cssSelector("input.login-button")).click();

		        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Digital downloads"))).click();

		        int addCount = driver.findElements(By.cssSelector("input[value='Add to cart']")).size();
		        for (int i = 0; i < addCount; i++) {
		            driver.findElements(By.cssSelector("input[value='Add to cart']")).get(i).click();
		        }

		        driver.findElement(By.linkText("Shopping cart")).click();

		        int count = driver.findElements(By.className("product-unit-price")).size();

		        double max = 0;
		        int index = 0;
		        String removedProduct = "";

		        for (int i = 0; i < count; i++) {

		            String priceText = driver.findElements(By.className("product-unit-price"))
		                                     .get(i).getText();

		            double price = Double.parseDouble(priceText.replaceAll("[^0-9.]", ""));

		            if (price > max) {
		                max = price;
		                index = i;

		                removedProduct = driver.findElements(By.className("product-name"))
		                                       .get(i).getText();
		            }
		        }

		        driver.findElements(By.name("removefromcart")).get(index).click();
		        driver.findElement(By.name("updatecart")).click();

     	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("order-summary-content")));

		        String pageText = driver.getPageSource();

		        soft.assertFalse(pageText.contains(removedProduct), "Product not removed");
		        Assert.assertFalse(pageText.contains(removedProduct));

		        driver.findElement(By.linkText("Log out")).click();
		        driver.close();

		        soft.assertAll();
		    }
	}
