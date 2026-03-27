package basics;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;                     
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Testcase {
    public WebDriver driver;

    @BeforeMethod
    public void preCondition() {

        // Open Browser
        driver = new ChromeDriver();

        // Maximize
        driver.manage().window().maximize();

        // Enter into DWS page
        driver.get("https://demowebshop.tricentis.com/");

        // Verify URL
        String expectedUrl = "https://demowebshop.tricentis.com/";
        String actualUrl = driver.getCurrentUrl();

        if(actualUrl.equals(expectedUrl)) {
            System.out.println("User is in Demo Web Shop Page");
        } else {
            System.out.println("User is not in correct page");
        }

        // Login
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("testuser@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("password123");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
    }

    @AfterMethod
    public void postCondition() {

        // Logout
        driver.findElement(By.linkText("Log out")).click();

        // Close Browser
        driver.quit();
    }
}

