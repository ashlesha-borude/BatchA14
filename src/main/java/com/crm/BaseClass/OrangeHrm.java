	package com.crm.BaseClass;

	import java.io.FileInputStream;
	import java.io.IOException;
	import java.time.Duration;
	import java.util.Properties;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.testng.annotations.AfterClass;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.Test;

	public class OrangeHrm {

		public static WebDriver driver;
		public Properties prop;
		
		
	    @BeforeClass
		
		public void preCondition() throws InterruptedException, IOException {
	       prop = new Properties();
			FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\confi.properties");
			prop.load(fis);
			 String browser = prop.getProperty("browser");
			 String url = prop.getProperty("url");
			
	    		
	    		if(browser.equalsIgnoreCase("chrome")) {
	    			driver= new ChromeDriver();
	    		}
	    		else if (browser.equals("edge")) {
	    			driver=new EdgeDriver();
	    			
	    		}
	    		else if (browser.equals("firefox")) {
	    			driver= new FirefoxDriver();
	    		}
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get(url);
		}
		@BeforeMethod
		public  void login() throws InterruptedException {
			Thread.sleep(2000);
			 String username = prop.getProperty("username");
			 String password = prop.getProperty("password");
			driver.findElement(By.xpath("//input[@name='username']")).sendKeys(username);
			driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
			driver.findElement(By.xpath("//button[@type='submit']")).click();	
		}
		
		@AfterClass
		public void postCondition() {
			driver.quit();
		}

	}


