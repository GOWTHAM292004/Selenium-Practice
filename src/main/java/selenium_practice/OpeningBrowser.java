package selenium_practice;
import java.time.Duration;
import org.openqa.selenium.chrome.ChromeDriver;
public class OpeningBrowser {
	 ChromeDriver driver;
	 public void launch() {
		 driver=new ChromeDriver();
		 driver.get("https://www.google.com/?zx=1766116196330&no_sw_cr=1");
	 }
	 public void maximize() {
		 driver.manage().window().maximize();
	 }
	 public void quit() {
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.quit();
	 }
	public static void main (String args[]) {
		OpeningBrowser d=new OpeningBrowser();
		d.launch();
		d.maximize();
		d.quit();
	}
}