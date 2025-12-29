package automation;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Class4 extends BaseClass
{
	@Test
	public void LoginFunctionality()
	{
		driver.findElement(By.xpath("//button[text()='Login']")).click();
        driver.findElement(By.id("username")).sendKeys("admin123");
        driver.findElement(By.id("password")).sendKeys("admin123");
        //Thread.sleep(4000)

        driver.findElement(By.xpath("//button[text()='Login to QKart']")).click();

        WebElement logoutDisplayed = driver.findElement(By.xpath("//button[text()='Logout']"));
        System.out.println("button displayed: "+logoutDisplayed.isDisplayed());

        System.out.println("Login successful, Logout button displayed");
	}

}

