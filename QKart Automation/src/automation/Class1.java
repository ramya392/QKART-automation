package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Class1 {

	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Naveen Kumar\\OneDrive\\Desktop\\jar files\\chromedriver142.exe");
		WebDriver driver= new  ChromeDriver();
		driver.get("https://crio-qkart-frontend-qa.vercel.app/");
		driver.manage().window().maximize();
		Thread.sleep(2000);

	//validate login button
			WebElement button=driver.findElement(By.xpath("//button[text()='Login']"));
			System.out.println("button displayed: "+button.isDisplayed());
			System.out.println("button enabled: "+button.isEnabled());
			
			//validate register button
			WebElement register=driver.findElement(By.xpath("//button[text()='Register']"));
			System.out.println("register button displayed: "+register.isDisplayed());
			System.out.println("register button enabled: "+register.isEnabled());
							
			//validate search TextBox button
			WebElement TextBox=driver.findElement(By.name("search"));
			System.out.println("TextBox displayed: "+TextBox.isDisplayed());
			System.out.println("TextBox enabled: "+TextBox.isEnabled());	
			
			driver.close();
		}
}
