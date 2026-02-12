package testpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class orderpage {

	static WebDriver driver;

	public void method17() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://automationexercise.com/payment");

	}

	public void method18() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"payment-form\"]/div[1]/div/input")).sendKeys("YSR JAGAN");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"payment-form\"]/div[2]/div/input")).sendKeys("9455 8386 4068");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"payment-form\"]/div[3]/div[1]/input")).sendKeys("970");
		Thread.sleep(2000);
		driver.findElement(By.name("expiry_month")).sendKeys("12");
		Thread.sleep(2000);
		driver.findElement(By.name("expiry_year")).sendKeys("2029");
		Thread.sleep(2000);

	}

	public void method19() throws InterruptedException {
		driver.findElement(By.cssSelector("button[data-qa='pay-button']")).click();
		Thread.sleep(2000);

	}

	public void method20() {

		String s = driver.getCurrentUrl();
		System.out.println(s);

	}

	public void method21() throws InterruptedException {
		driver.findElement(By.cssSelector("a[data-qa='continue-button']")).click();
		Thread.sleep(2000);

	}

}
