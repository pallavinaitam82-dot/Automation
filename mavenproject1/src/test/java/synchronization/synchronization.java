package synchronization;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class synchronization {

	public static void main(String[] args) {
     WebDriver driver=new ChromeDriver();
     driver.get("https://www.amazon.in/");
	
     driver.getTitle();
     driver.getCurrentUrl();
     driver.getPageSource();
     driver.getWindowHandle();
     driver.switchTo();
	}

}
