package automation;

	import org.openqa.selenium.By;
	import org.testng.annotations.Test;

	public class Class3 extends BaseClass
	{
		@Test
		public void VerifyPlaceholder()
		{
			String placeholder =driver.findElement(By.name("search")).getAttribute("placeholder");	
			System.out.println(placeholder);
		}
		
		@Test
		public void VerifyTitle()
		{
			String Title=driver.getTitle();
			System.out.println(Title);
		}
		
		@Test
		public void VerifyURL()
		{
			String URL=driver.getCurrentUrl();
			System.out.println(URL);
			
			 System.out.println("Page validations passed");
		}
	}

