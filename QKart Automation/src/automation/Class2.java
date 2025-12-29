package automation;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

	public class Class2 extends BaseClass{
		WebDriver driver;
		@Test
		public void TotalImages()
		{
			 List<WebElement> images = driver.findElements(By.tagName("img"));
		        System.out.println("Total Images: " + images.size());

		        List<WebElement> links = driver.findElements(By.tagName("a"));
		        System.out.println("Total Links: " + links.size());
		}

	}


