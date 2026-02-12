package testpages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class contactpage {

	static WebDriver driver;

	public void method22() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		driver.get("https://automationexercise.com/");

		driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a")).click();
		driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("hdh@gmail.com");
		driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("143dillu");
		driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();

		driver.findElement(By.linkText("Contact us")).click();

	}

	public void method23() {
		driver.findElement(By.name("name")).sendKeys("Dillu");
		driver.findElement(By.name("email")).sendKeys("Dillu@gmail.com");
		driver.findElement(By.cssSelector("input[type='text']")).sendKeys("About my order");

		driver.findElement(By.id("message")).sendKeys("How much time it will take to deliver");

	}

	public void method24() {
		driver.findElement(By.xpath("//*[@id=\"contact-us-form\"]/div[6]/input")).click();

	}

	public void method25() {
		driver.switchTo().alert().accept();
	}

	public void method26() {
		driver.findElement(By.linkText("Home")).click();
		driver.findElement(By.linkText("Logout")).click();
		driver.quit();
	}

}
