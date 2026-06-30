package pages;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import utils.TestData;

public class MainLayout {
	Browser browser;
	Page page;
	
public void setup()
{
     browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(300));
	page=browser.newPage();
	page.navigate(TestData.LoginUrl);
	page.locator("#CompanyUserId").fill(TestData.UserId);
	page.locator("#CompanyPassword").fill(TestData.Password);
	page.locator("#btnLogin").click();
	
}
@Given("user home page")
public void home()
{
	setup();
	page.navigate(TestData.HomeUrl);
}


@When("click master dropdown list")	
public void masterdrop()
{
page.locator("xpath=//a[text()='Master']").click();
}

	
	
	
	
	
	
	
	
	
	
	
	

}
