package Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AurazoneTest {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://test.aurazone.shop/");
		System.out.println("Title: " + driver.getTitle());
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//h3[@class='text-slate-900 font-bold text-sm sm:text-base leading-tight mb-2 line-clamp-2 min-h-10 group-hover:text-orange-600 transition-colors']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//button[contains(text(),'Add')])")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//a[contains(@href,'cart')])")).click();
		Thread.sleep(2000);
		
		driver.quit();
		
	}

}
