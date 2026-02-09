package LoginPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
	By redirect=By.partialLinkText("ログイン");
	By username=By.xpath("//input[@id='username']");
	By password=By.xpath("//input[@id='password']");
	By submit=By.className("submit");
	
	public LoginPage (WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void redirect()
	{
		driver.findElement(redirect).click();
	}
	public void enterusername(String user)
	{
		driver.findElement(username).sendKeys(user);
	}
	public void enterpass(String pass)
	{
		driver.findElement(password).sendKeys(pass);
	}
	public void clickonsubmit()
	{
		driver.findElement(submit).click();
	}
	
	
	
}
