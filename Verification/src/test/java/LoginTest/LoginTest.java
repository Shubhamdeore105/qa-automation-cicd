package LoginTest;

import org.testng.annotations.Test;

import Base.Base;
import LoginPage.LoginPage;

public class LoginTest extends Base
{
	@Test
	public void verifylogin()
	{
		LoginPage login=new LoginPage(driver);
		
		login.redirect();
		login.enterusername("shubhamdeore123@yopmail.com");
		login.enterpass("password123");
		login.clickonsubmit();
	}
	

}
