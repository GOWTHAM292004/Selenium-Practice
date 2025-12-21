package selenium_practice;

import org.openqa.selenium.chrome.ChromeDriver;

public class maximizeandminizizeScreen {
	public static void main(String args[]) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.manage().window().minimize();
		driver.quit();
	}
}
