package automation;

	import java.time.Duration;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.Parameters;


	public class BaseClass 
	{
		WebDriver driver;
		
		@Parameters("browser")
		@BeforeMethod
		public void Launch(String browser) throws Exception 
		{
			if(browser.equalsIgnoreCase("chrome"))
			{
				driver = new ChromeDriver();  
			}
			
			else if(browser.equalsIgnoreCase("firefox"))
			{
				driver = new FirefoxDriver();  
			}
	          
			Thread.sleep(2000);
			//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	        driver.get("https://crio-qkart-frontend-qa.vercel.app/");
	        driver.manage().window().maximize();
	       
	    }
		
		@AfterMethod
		public void Close()
		{
			driver.close();
		}
		}


