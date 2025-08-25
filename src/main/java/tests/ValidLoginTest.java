package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidLoginTest {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\WebDriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/login");

        driver.findElement(By.id("userName")).sendKeys("githmi1");
        driver.findElement(By.id("password")).sendKeys("Githmi@1234");
        driver.findElement(By.id("login")).click();

        Thread.sleep(50000);
        boolean success = driver.findElement(By.id("userName-value")).isDisplayed();
        System.out.println(success ? " Valid Login Passed" : " Valid Login Failed");

        driver.quit();
    }
}

