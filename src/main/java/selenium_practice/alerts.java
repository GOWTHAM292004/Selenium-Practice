package selenium_practice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class alerts {
	ChromeDriver driver=new ChromeDriver();
	public void alert() throws InterruptedException {
		driver.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
		driver.manage().window().maximize();
		
		//Normal alert
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[text()='Alert']")).click();
		Alert alert=driver.switchTo().alert();
		alert.accept();
		
		//alert with timings
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@onclick='myMessage()']")).click();
		Thread.sleep(5000);
		alert=driver.switchTo().alert();
		alert.accept();
		
		//alert with accept or dismiss
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@onclick='myDesk()']")).click();
		alert=driver.switchTo().alert();
		alert.dismiss();
		
		//alert with prompt
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@onclick='myPromp()']")).click();
		alert=driver.switchTo().alert();
		alert.sendKeys("Hello World!!!");
		alert.accept();
		
		//quit the window
		driver.quit();
	}
	
	public static void main(String[] args) throws InterruptedException {
		alerts a=new alerts();
		a.alert();
	}

}
