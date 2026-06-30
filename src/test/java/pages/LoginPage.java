package pages;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.TestData;

public class LoginPage {
	Browser browser;
	Page page;
@Given("that admin is on the login page")
public void setUp()
{
	browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
	page=browser.newPage();
	page.navigate(TestData.LoginUrl);
}

@When("admin enters UserId and Password")
public void Login()
{
	page.locator("#CompanyUserId").fill(TestData.UserId);
	page.locator("#CompanyPassword").fill(TestData.Password);
}
	
@And("clicks on login button")
public void LoginButton()
{
	page.locator("#btnLogin").click();
}

@Then("admin succesfully navigate to home page")
public void Verify()
{
	PlaywrightAssertions.assertThat(page).hasURL("http://192.168.1.1:8001/Home/IndexPage");
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
