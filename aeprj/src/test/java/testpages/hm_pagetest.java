
package testpages;

import java.io.File;
import java.io.IOException;
import org.openqa.selenium.io.FileHandler;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import log4jprjdemo.log4jprjmain;

public class hm_pagetest {
	private static Logger logger = (Logger) LogManager.getLogger(log4jprjmain.class);
	static WebDriver driver;

	@Test
	public void method1() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://automationexercise.com/");
		logger.info("Browser is open");
		driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a")).click();
	}

	@Test(dependsOnMethods="method1")
	public void method2() {
		driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("abhi@gmail.com");
		driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("1234");

	}

	@Test
	public void method3() {
		driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();

	}

	public void method4() {
		System.out.println("Login failed.");
		WebElement errorMessage = driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[1]/div[1]/form/p"));
		System.out.println("Error: " + errorMessage.getText());

	}
	public void captureScreen(String scrshort) throws IOException {
	     TakesScreenshot ts = (TakesScreenshot) driver;
	     File source = ts.getScreenshotAs(OutputType.FILE);
	         File destination = new File("/home/labuser/Desktop/" + scrshort + ".png");
	         FileHandler.copy(source, destination);
	         System.out.println("Screenshot captured: " + scrshort);
	     } 
	
	

	public void method5() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://automationexercise.com/");
		driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a")).click();

	}

	public void method6() {
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/h2")).getText();

	}

	public void method7() {
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[2]")).sendKeys("abhi");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[3]")).sendKeys("hdh@gmail.com");

	}

	public void method8() {
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/button")).click();

	}

	public void method9() {
		WebElement exist =driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/p"));
		System.out.println("Error:" + exist.getText());

	}

	public void method10() {
		driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("hdh@gmail.com");
		driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("143dillu");
		driver.quit();

	}

}
