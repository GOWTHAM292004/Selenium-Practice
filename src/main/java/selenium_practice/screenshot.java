package selenium_practice;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class screenshot {
	ChromeDriver driver=new ChromeDriver();
	public void ScreenShot() throws IOException {
		driver.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
		driver.manage().window().maximize();
		
		//Screenshot full screen
		File src1=driver.getScreenshotAs(OutputType.FILE);
		File des1=new File("C:\\Users\\GOWTHAM\\OneDrive\\Desktop\\java basic\\Selenium_Practice\\Snaps\\img1.png");
		FileUtils.copyFile(src1,des1);
		
		//Screenshot a particular list
		WebElement listelement=driver.findElement(By.xpath("//div[@class='col-md-8 col-lg-8 col-xl-8']"));
		File src2=listelement.getScreenshotAs(OutputType.FILE);
		File des2=new File("C:\\Users\\GOWTHAM\\OneDrive\\Desktop\\java basic\\Selenium_Practice\\Snaps\\img2.png");
		FileUtils.copyFile(src2, des2);
		
		//Screenshot a particular list
		WebElement element=driver.findElement(By.xpath("//label[text()='Click Button to see alert']"));
		File src3=element.getScreenshotAs(OutputType.FILE);
		File des3=new File("C:\\Users\\GOWTHAM\\OneDrive\\Desktop\\java basic\\Selenium_Practice\\Snaps\\img4.png");
		FileUtils.copyFile(src3, des3);
		
		//quit the window
		driver.quit();
	}
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		screenshot sc=new screenshot();
		sc.ScreenShot();
	}

}
