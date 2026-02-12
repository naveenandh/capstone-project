package testpages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class addtocartpage {

	static WebDriver driver;

	@Test(priority=1)
	public void method11() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		driver.get("https://automationexercise.com/");

		driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a")).click();
		driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("hdh@gmail.com");
		driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("143dillu");
		driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();

		driver.navigate().to("https://automationexercise.com/view_cart");
		//driver.findElement(By.xpath("//*[@id=\"empty_cart\"]/p/a/u")).click();

	}

	@Test(priority=2)
	public void method12() {
		driver.navigate().to("https://automationexercise.com/products");

	}

	@Test(priority=3)
	public void method13() throws InterruptedException {
		//Thread.sleep(4000);
		driver.findElement(By.xpath("//*[@id=\"accordian\"]/div[2]/div[1]/h4/a")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//*[@id=\"Men\"]/div/ul/li[1]/a")).click();
		Thread.sleep(4000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		driver.findElement(By.xpath("/html/body/section/div/div[2]/div[2]/div/div[2]/div/div[2]/ul/li/a")).click();
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
	
	}

	@Test(priority=4)
	public void method14() throws InterruptedException {
		driver.findElement(By.xpath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/span/button")).click();
		Thread.sleep(2000);

	}

	@Test(priority=5)
	public void method15() {
		driver.findElement(By.xpath("//*[@id=\"cartModal\"]/div/div/div[3]")).click();

	}

	@Test(priority=6)
	public void method16() throws InterruptedException {
		driver.navigate().to("https://automationexercise.com/view_cart");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"do_action\"]/div[1]/div/div/a")).click();
		driver.findElement(By.xpath("//*[@id=\"ordermsg\"]/textarea")).sendKeys("I am ordering two shirts");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"cart_items\"]/div/div[7]/a")).click();
        driver.quit();
	}

}
