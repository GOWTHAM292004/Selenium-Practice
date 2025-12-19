package selenium_practice;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findallelements {
	ChromeDriver driver=new ChromeDriver();
	public void FindElemets() {
		driver.get("https://in.bookmyshow.com/cinemas/chennai/sivasakthi-cinemas-rgb-4k-laser-padi/buytickets/SSCC/20251219");
		driver.manage().window().maximize();
		List <WebElement> list=driver.findElements(By.xpath("//*[contains(text(),'Movies')]"));
		Set<WebElement> list2=new HashSet(list);
		for (WebElement element:list2) {
			System.out.println(element.getText());
		}
		driver.quit();
	}
	public static void main(String args[]) {
		findallelements d=new findallelements();
		d.FindElemets();
	}
}
