package automation;


import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Class5 extends BaseClass 
{
	@Test
	public void VerifyClickButtonWithoutCredentials()
	{
		// Open login popup
        driver.findElement(By.xpath("//button[text()='Login']")).click();

        // Click login without entering credentials
        driver.findElement(By.xpath("//button[text()='Login to QKart']")).click();
        driver.findElement(By.xpath("//button[text()='Login to QKart']")).click();

        // Capture validation messages
        List<WebElement> messages = driver.findElements(By.className("Toastify__toast-body"));

        // Validation
        Assert.assertTrue(messages.size() > 1,
                "Multiple validation messages are not displayed");

        System.out.println("Bug validated: Login button allows repeated clicks");

	}

}

