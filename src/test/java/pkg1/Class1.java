package pkg1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Class1
{

	public static void main(String[] args) throws InterruptedException
    {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.youtube.com");
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		driver.close();
		
	}
}
