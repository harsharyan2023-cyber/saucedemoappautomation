package saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(20000);
		driver.findElement(By.xpath("//*[text()='Sauce Labs Backpack']")).click();
		Thread.sleep(20000);
		driver.findElement(By.xpath("//button[@data-test='add-to-cart']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@id='checkout']")).click();	
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='first-name']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@id='last-name']")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[@id='postal-code']")).sendKeys("695013");
		driver.findElement(By.xpath("//input[@id='continue']")).click();
		driver.findElement(By.xpath("//button[@id='finish']")).click();
		Thread.sleep(20000);
		String text = driver.findElement(By.xpath("//div[text()='Your order has been dispatched, and will arrive just as fast as the pony can get there!']")).getText();
		System.out.println(text);
		System.out.println(text.contains("Your order has been dispatched, and will arrive just as fast as the pony can get there!"));
	
		
		// TODO Auto-generated method stub

	}

}
