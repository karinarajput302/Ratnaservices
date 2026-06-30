package pages.master;


import java.nio.file.Paths;

import org.testng.Assert;
import org.testng.internal.thread.ThreadExecutionException;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;

import utils.TestData;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class Clientpage {
	Browser browser;
	Page page;

	public void setup1()
	{
		browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(300));
		page=browser.newPage();
		page.navigate(TestData.LoginUrl);
		page.locator("#CompanyUserId").fill(TestData.UserId);
		page.locator("#CompanyPassword").fill(TestData.Password);
		page.locator("#btnLogin").click();
		page.navigate(TestData.HomeUrl);
		
	}
	
	@Given("user on masterdropdown")
	public void list()
	{
		setup1();
		page.locator("xpath=//a[text()='Master']").click();
	}
	@When("user click on Clint Master")
	public void clintmater()
	{
		page.getByText(" Client Master").click();
	}
	@And("user click on create clint")
	public void createclint()
	{
		page.getByText(" Create Client").click();
		
	}
	@Then("create client visibal")
	public void clint()
	{
		PlaywrightAssertions.assertThat(page).hasURL(TestData.clinturl);
	}
	
	//@Given("user is on client page")
	//public void clintsetup()
	//{
		//page.navigate(TestData.clinturl);
	//}
	
	
	
	
	
	/*
	@When("user on company code and verify company name,clientcode")
	public void clintdetail()
	{
		page.locator("#CompanyCode").selectOption("109000 SNEHA ENTERPRISES");
		PlaywrightAssertions.assertThat(page.locator("#CompanyName")).isVisible();
		PlaywrightAssertions.assertThat(page.locator("#ClientCode")).isVisible();
		
	}
	@And("user on client name,ownership,clientwebsite")
	public void clintdetails2()
	{
		page.locator("#ClientName").fill("sneha");
		page.locator("#OwnershipType").selectOption("Partnership Firms");
		page.locator("#ClientWebSite").fill("https://www.sunrise.com");
		
		
	}
	@And("user on clint logo click and select file and click next")
	public void clientdetails3()
	{
		page.locator("#clientIcon").setInputFiles(Paths.get("C:\\\\Users\\\\Revati\\\\OneDrive\\\\New Folder\\\\logo.png"));
	    page.locator(".Client-next").first().click();
	
	}
	
	@Then("user should navigate next page client address page")
	public void clintaddress()
	{
		PlaywrightAssertions.assertThat(page.getByText("Client Address "));
	}
	
	@Given("user in Client Address page")
	public void clientadress1()
	{
		page.getByTestId("Client Address ").isVisible();
	}
	@When("user add pincode & State")
	public void clientpincode()
	{
		page.locator("#Client_Addr").fill("411035");
		page.locator("#ClientAddress_State").selectOption("Maharashtra");
		
	}
	@Then("address1,address2,village,district,city,&country should be autofill")
	public void clientauto()
	{
		PlaywrightAssertions.assertThat(page.locator("#AddressLine1")).not().isEmpty();
		PlaywrightAssertions.assertThat(page.locator("#AddressLine2")).not().isEmpty();
		PlaywrightAssertions.assertThat(page.locator("#Village_Taluka")).not().isEmpty();
		PlaywrightAssertions.assertThat(page.locator("#City")).not().isEmpty();
		PlaywrightAssertions.assertThat(page.locator("#District")).not().isEmpty();
		//PlaywrightAssertions.assertThat(page.locator("#ClientAddress_State")).not().isEmpty();
		PlaywrightAssertions.assertThat(page.locator("#ClientAddress_Country")).not().isEmpty();
		
	}
	@When("user address page click next")
	public void clientnext()
	{
		page.locator(".Client-next").nth(1).click();
	}
	@Then("navigate to next page visible")
	public void contact()
	{
		page.locator("xpath=//p[text()='Contact Details ']").isVisible();
	}
	@Given("user in contact Details page")
	public void contactpage()
	{
		page.locator("xpath=//p[text()='Contact Details ']").isVisible();
	}
	@When("user add contact details name,mobstdcode,mobno,land1std,land1no,land2std,land2no,land3std,land3no,email")
	public void details()
	{
		page.locator("#ContactPerson").fill("karina");
		page.locator("#MobileOfficial_std_code").fill("+91");
		page.locator("#MobileOfficial").fill("7775870689");
		page.locator("#Contact_LandLine_No_1_std_code").fill("011");
		page.locator("#LandLine_No_1").fill("45871236");
		page.locator("#Contact_LandLine_No_2_std_code").fill("022");
		page.locator("#LandLine_No_2").fill("36784521");
		page.locator("#Contact_LandLine_No_3_std_code").fill("020");
		page.locator("#Contact_LandLine_No_3").fill("45896321");
		page.locator("#EmailIdOfficial").fill("karina@gmail.com");
		page.locator(".Client-next").nth(2).click();
	}
	
	@Then("user navigate next page")
	public void nextowner()
	{
		page.locator("xpath=//p[text()='Owner Details '] ").isVisible();
	}
	
	@Given("user in owner details page")
	public void ownerpage()
	{
		page.locator("xpath=//p[text()='Owner Details '] ").isVisible();
	}
	@When("fname,designation,mobno1,dateforposition,father-husban,pan,Email,ReaponsibleType")
	public void ownerpage1()
	{
		page.locator("#Owner_Firstname").fill("karina");
		page.locator("xpath=//select[@data-bind='value:OwnerStatus ,uniqueName: true']").selectOption("Managing Partners");
		page.locator("#OwnerMobileNo").fill("7775870689");
		page.locator("xpath=//input[@data-bind='value:OwnerDateInPosition ,uniqueName: true']").fill("27/12/2004");
		page.locator("#Owner_Middlename").fill("sneha");
		page.locator("#owner_Pan").fill("GIFPR9975R");
		page.locator("#Owner_Email").fill("karina230@gmail.com");
		page.locator("xpath=//select[@data-bind='value:OwnerResponsibleType ,uniqueName: true']").selectOption("Owner");
		
		
	}
	
	@And("lname,DIN,ResidentalAddress,PTEC code,gender,birtdate,isprimary")
	public void ownerpage1detail()
	{
		page.locator("#Owner_Lastname").fill("Rajput");
		page.locator("#Owner_Din").fill("01234567");
		page.locator("xpath=//textarea[@placeholder='Residential Address']").fill("bijlinagar akurdi pune ");
		page.locator("#OwnerPTECCode").fill("27ABCDE1234F1P");
		page.locator("#Owner_Gender").selectOption("Female");
		page.locator("#Owner_DOB").fill("27/06/2004");
		page.locator("xpath=//select[@data-bind='value: OwnerIsPrimary ,uniqueName: true']").selectOption("Yes");
		PlaywrightAssertions.assertThat(page.locator("#btnOwnerAdd")).isEnabled();
		}
	
	@And("click on row button Add Row & click Remove Row and click next")
	public void row() throws InterruptedException
	{
	
		page.locator("#btnOwnerAdd").click();
		page.locator("#btnOwnerDelete").nth(1).click();
		
		page.locator(".Client-next").nth(3).click();
		
	}
    
	@Then("successfully Registration detail 1 display")
	public void owner1detail()
	{
	page.locator("xpath=//p[text()='Registration Details 1']").isVisible();
	}
	@Given("user on Registration detail 1")
	public void registration1()
	{
		page.locator("xpath=//p[text()='Registration Details 1']").isVisible();
	}
	@When("user on shop act no checkbox click and enter number,date & choosefile")
	public void registration1shop() throws InterruptedException
	{
		page.locator("#cbShopActNo").check();
		page.locator("#Doc_0__DocNumber").fill("SA2026001234");
		page.locator("#Doc_0__DocDate").fill("15/01/2026");
		page.locator("#fuShopActNo").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
		Thread.sleep(2000);
	}
	@And("user on shop act copy no checkbox click and enter copy number,date & choosefile")
	public void registration1shop2() throws InterruptedException
	{
		page.locator("#cbShopActCopyNo").check();
		page.locator("#Doc_1__DocNumber").fill("SAC2026001234");
		page.locator("#Doc_1__DocDate").fill("15/01/2026");
		page.locator("#fuShopActCopyNo").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
		Thread.sleep(2000);
	}
	@And("user on ESIC Code No checkbox click and enter number,date & choosefile")
	public void registration1ESI() throws InterruptedException
	{
		page.locator("#cbESICNo").check();
		page.locator("#Doc_2__DocNumber").fill("31001234560000999");
		page.locator("#Doc_2__DocDate").fill("01/01/2026");
		page.locator("#fuESICNo").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
		
	}
	@And("user on PF Code No checkbox click and enter number,date & choosefile")
	public void registration1PFI() throws InterruptedException
	{
		page.locator("#cbPFNo").check();
		page.locator("#Doc_3__DocNumber").fill("MH/PUN/1234567/000");
		page.locator("#Doc_3__DocDate").fill("01/01/2026");
		page.locator("#fuPFNo").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
		Thread.sleep(2000);
	}
	@And("user on PT Code No checkbox click and enter number,date & choosefile")
	public void registration1PT() throws InterruptedException
	{
		page.locator("#cbPTNo").check();
		page.locator("#Doc_4__DocNumber").fill("27ABCDE1234F1P");
		page.locator("#Doc_4__DocDate").fill("01/01/2026");
		page.locator("#fuPTNo").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
		Thread.sleep(2000);
	}
	@And("user on Welfare Fund No checkbox click and enter number,date & choosefile")
	public void registration1Fundno() throws InterruptedException
	{
		page.locator("#cbWelfareFundNo").check();
		page.locator("#Doc_5__DocNumber").fill("WF2026001234");
		page.locator("#Doc_5__DocDate").fill("01/01/2026");
		page.locator("#fuWelfareFundNo").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
		Thread.sleep(2000);
	}
	@And("user on Service Tax No checkbox click and enter number,date & choosefile")
	public void registration1Taxno() throws InterruptedException
	{
		page.locator("#cbServiceTaxNo").check();
		page.locator("#Doc_6__DocNumber").fill("ST1234567890");
		page.locator("#Doc_6__DocDate").fill("01/01/2026");
		page.locator("#fuServiceTaxNo").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
		Thread.sleep(2000);
	}
	@And("user on TIN No checkbox click and enter number,date & choosefile")
	public void registration1TINno() throws InterruptedException
	{
		page.locator("#cbTinNo").check();
		page.locator("#Doc_7__DocNumber").fill("27123456789V");
		page.locator("#Doc_7__DocDate").fill("01/01/2026");
		page.locator("#fucbTinNo").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
		Thread.sleep(2000);
	}
	@And("user on PAN Card No checkbox click and enter number,date & choosefile")
	public void registration1Panno() throws InterruptedException
	{
		page.locator("#cbPanNo").check();
		page.locator("#Doc_8__DocNumber").fill("ABCDE1234F");
		page.locator("#Doc_8__DocDate").fill("01/01/2026");
		page.locator("#fuPanNoDate").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
		Thread.sleep(2000);
	}
	@And("user on LIN No checkbox click and enter number,date & choosefile")
	public void registration1LINno() throws InterruptedException
	{
		page.locator("#cbLINNo").check();
		page.locator("#Doc_9__DocNumber").fill("1234567890123");
		page.locator("#Doc_9__DocDate").fill("01/01/2026");
		page.locator("#fucbLINNo").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
		Thread.sleep(2000);
	}
	@And("click on next button")
	public void registration1next()
	{
		page.locator(".Client-next").nth(4).click();
	}
	@Then("user successfully save details and navigate to next page")
	public void  registration2()
	{
		page.locator("xpath=//a[text()='Registration Details 2']").isVisible();
	}
	@Given("user on Registration detail2 page")
	public void  registration2page()
	{
		page.locator("xpath=//a[text()='Registration Details 2']").isVisible();
	}
	@When("user verify GST no autogenerate,enter Documentno,dateResistration & upload")
	public void registration2details()
	{
		PlaywrightAssertions.assertThat(page.locator("xpath=//input[@placeholder='Document Name']")).not().isEmpty();
		page.locator("xpath=//input[@name='ko_uniqueo_0']").fill("1");
		page.locator("xpath=//input[@name='ko_uniqued_0']").fill("01/01/2026");
		page.locator("xpath=//input[@name='ko_uniques_0']").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
		
		
	}
	@And("user click Gst row and fill")
	public void registration2details2()
	{
	page.locator("xpath=//button[text()=' GST Row']").click();
	//PlaywrightAssertions.assertThat(page.locator("xpath=//input[@placeholder='Document Name']")).not().isEmpty();
	page.locator("xpath=//input[@name='ko_uniqueo_1']").fill("2");
	page.locator("xpath=//input[@name='ko_uniqued_1']").fill("02/01/2026");
	page.locator("xpath=//input[@name='ko_uniques_1']").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
	}
	@And("user add row click & delete")
	public void registration2details3()
	{
		page.locator("xpath=//button[text()=' Row']").click();
		page.locator("xpath=//a[@data-bind='click: $root.removeDocs']").click();
	}
	@And("click next button")
	public void registration2details4()
	{
		page.locator(".Client-next").nth(5).click();
	}
	@Then("verify navigate to next page authority page")
	public void authopage()
	{
		page.locator("xpath=//p[text()='Authority ']").isVisible();
	}
	@Given("user on authority page")
	public void authopage1()
	{
		page.locator("xpath=//p[text()='Authority ']").isVisible();
	}
	@When("user click select all option")
	public void authopage2()
	{
		page.locator("#select_all").click();
	}
    /*@And("user dont want some option")
    public void authopage3()
	{
		page.locator("xpath=//span[text()='Bank']").uncheck();
		page.locator("xpath=//span[text()='Create']").uncheck();
	}*/
   /* @And("click next login details")
    public void authopage4()
	{
    	page.locator(".Client-next").nth(6).click();
	}
    @Then("user navigate successfully login page")
    public void login1page()
    {
    	page.locator("xpath=//p[text()='Login Details ']").isVisible();
    }
    @Given("user on login page")
    public void loginpage()
    {
    	page.locator("xpath=//p[text()='Login Details ']").isVisible();
    }
    @When("user on login page select date,EmployeId,Prefix,Handleby")
    public void loginpage1()
    {
    	page.locator("#ServiceActiveDate").fill("12/04/2005");
    	page.locator("xpath=//input[@class='radio-inline Incremental1']").check();
    	page.locator("#Prefix").fill("CLT0001");
    	page.locator("#HandledBy").selectOption("Customer");
    }
    @And("user click on credential details enter user id,password & re-confirmed password")
    public void loginpage2()
    {
    	page.locator("xpath=//span[text()='New']").click();
    	page.locator("#ClientUserId").fill("karinarajput");
    	page.locator("#ClientPassword").fill("karina@123");
    	page.locator("#ConfirmPassword").fill("karina@123");
    }
    @And("click submit")
    public void loginpage3()
    {
    	page.locator("#btnSaveData").click();
    	page.locator("#btn_Cancel").click();
    }
    @Then("user successfully submit then navigate to first page")
    public void loginpagefirstpage()
    {
    	PlaywrightAssertions.assertThat(page.locator("xpath=//p[text()='Client Details ']")).isVisible();
    }*/
    
    
	
                               // Negative Testing //
	
	
	
    
   /* @Given("user on companycode")
    public void companycode()
    {
    	page.locator("xpath=//label[text()='Company Code:']").isVisible();
    	
    }
    @When("user didnt select option click on last button and submit")
    public void companycode1()
    {
    	page.locator("xpath=//select[@name='CompanyCode']").selectOption("--Select Company Code--");
    	page.locator("xpath=//a[@class='Client-last']").first().click();
    	page.locator("#btnSaveData").click();
    	
    }
    @Then("page navigate to Client details page show msg companycode field 'This field required'")
    public void companycode2()
    {
    	page.locator("xpath=//p[text()='Client Details ']").isVisible();
    	String ExpectedResult = "This field is required.";
    	Assert.assertEquals(ExpectedResult, "This field is required.");
    }*/
    
	
	/* @Given("user on client name field")
	    public void clientname()
	    {
	    	page.locator("xpath=//label[text()='Client Name:']").isVisible();
	    	
	    }
	    @When("user enter 51 alphabet-numeber-symbol")
	    public void clientname1()
	    {
	    	page.locator("xpath=//input[@id='ClientName']").fill("karinarajputathnbvcfrt@gfdsaertyuimhfdsc1234567890f");
	    	
	    }
	    @Then("client name field should not accept more than 50")
	    public void companycode2()
	    {
	    	page.locator("xpath=//p[text()='Client Details ']").isVisible();
	    	String ExpectedResult = "karinarajputathnbvcfrt@gfdsaertyuimhfdsc1234567890";
	    	Assert.assertEquals(ExpectedResult, "karinarajputathnbvcfrt@gfdsaertyuimhfdsc1234567890f");
	
	    }
	*/
	
   /* @Given("user on client name field")
    public void clientname()
    {
    	page.locator("xpath=//label[text()='Client Name:']").isVisible();
    	
    }
    @When("user put empty field click on last button and submit")
    public void clientname1()
    {
    	page.locator("xpath=//input[@id='ClientName']").fill("");
    	page.locator("xpath=//a[@class='Client-last']").first().click();
    	page.locator("#btnSaveData").click();
    }
    @Then("show error msg on clientName'This field is required'")
    public void companycode2()
    {
    	page.locator("xpath=//p[text()='Client Details ']").isVisible();
    	page.locator("xpath=//label[@id='ClientName-error']").isVisible();
    	String ExpectedResult = "This field is required.";
    	Assert.assertEquals(ExpectedResult, "This field is required.");
    }*/
	

	
	/*@Given("user is on ownership type field")
	public void OwnershipTyp1()
	{
		page.locator("xpath=//input[@id='ClientWebSite']").isVisible();
		
	}
	@When("user not select ownership type option")
	public void OwnershipTyp2()
	{
		page.locator("xpath=//select[@id='OwnershipType']").selectOption("--Select Ownership Type--");
		page.locator("xpath=//a[@class='Client-last']").first().click();
    	page.locator("#btnSaveData").click();
	}
    @Then("show msg on owner fiels 'This field mandatory'")
    public void OwnershipTyp3()
    {
    page.locator("xpath=//p[text()='Client Details ']").isVisible();
	page.locator("xpath=//label[@id='OwnershipType-error']").isVisible();
	String ExpectedResult = "This field is required.";
	Assert.assertEquals(ExpectedResult, "This field is required.");
    	
    }*/
	/*@Given("user on client website field")
	public void Website1()
	{
		page.locator("xpath=//input[@id='Client Website:']").isVisible();
		
	}
	@When("user fill invalid url")
	public void  Website2()
	{
		page.locator("xpath=//input[@id='ClientWebSite']").fill("http://hjdhueeks");
		
    }
    @Then("show error msg on client website filed 'please enter valid URL'")
    public void  Website3()
    {
    page.locator("xpath=//p[text()='Client Details ']").isVisible();
	page.locator("xpath=//label[@id='ClientWebSite-error']").isVisible();
	String ExpectedResult = "Please enter a valid URL.";
	Assert.assertEquals(ExpectedResult, "Please enter a valid URL.");
    	
    }*/
	/*@Given("user on clientwebsite field")
	public void Website1()
	{
		page.locator("xpath=//input[@id='Client Website:']").isVisible();
		
	}
	@When("user fill invalid url and click next field or next button")
	public void  Website2()
	{
		page.locator("xpath=//input[@id='ClientWebSite']").fill("http://hjdhueeks");
		page.locator(".Client-next").first().click();
		
    }
    @Then("should be show error msg like 'Enter Correct URL'")
    public void  Website3()
    {
    page.locator("xpath=//p[text()='Client Details ']").isVisible();
	String ExpectedResult = "Enter correct url";
	Assert.assertEquals(ExpectedResult, "Enter correct url");
    }*/
	
	/*@Given("user on choose file")
	public void clientlogo1()
	{
		page.locator("xpath=//label[text()='Client Logo:']").isVisible();
		
	}
	@When("user choose pdf file")
	public void  clientlogo2()
	{
		/*page.locator("xpath=//input[@id='clientIcon']").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Karina\\SQL.sql"));
		//page.locator(".Client-next").first().click();*/
		
   /* }
    @Then("field should be show erroe msg 'Only image formats are allowed'")
    public void  clientlogo3()
    {
    page.locator("xpath=//p[text()='Client Details ']").isVisible();
	String ExpectedResult = "Only image formats are allowed";
	Assert.assertEquals(ExpectedResult, "Only image formats are allowed");
    }*/
	
	/*@Given("user on choose file field")
	public void clientlogo1()
	{
		page.locator("xpath=//label[text()='Client Logo:']").isVisible();
		
	}
	@When("user not choose file & click last button and submit")
	public void  clientlogo2()
	{
		page.locator("xpath=//input[@id='clientIcon']");
		page.locator(".Client-next").first().click();
		
    }
    @Then("should be show error msg 'This field required'")
    public void  clientlogo3()
    {
    page.locator("xpath=//p[text()='Client Details ']").isVisible();
	page.locator("xpath=//label[@id='clientIcon-error']").isVisible();
	String ExpectedResult = "This field is required.";
	Assert.assertEquals(ExpectedResult, "This field is required.");
    }*/	
	/*@Given("user in Client Address page")
	public void clientadress1()
	{
		page.locator("xpath=//a[text()='Client Address']").click();
	}
	
	@When("user enter invalid pin code using alpha,symbol")
	public void  clientlogo2()
	{
		page.locator("xpath=//input[@name='ClientAddress.Pincode']").fill("wsfgb45");
		//page.locator(".Client-next").first().click();
		
    }
    @Then("pincode field should not accept and show msg 'This field required'")
    public void  clientlogo3()
    {
    //page.locator("xpath=//a[text()='Client Address']").isVisible();
	//page.locator("xpath=//label[@id='Client_Addr-error']").isVisible();
	String ExpectedResult = "This field is required.";
	Assert.assertEquals(ExpectedResult, "This field is required.");
    }*/
	/*
	@Given("user in ClientAddress page")
	public void clientadress1()
	{
		page.locator("xpath=//a[text()='Client Address']").click();
	}
	
	@When("user not fill pin code")
	public void  clientlogo2()
	{
		page.locator("xpath=//input[@name='ClientAddress.Pincode']").fill("");
		page.locator("xpath=//a[@class='Client-last']").nth(1).click();
		
		
    }
    @Then("pincode field empty and submit should not accept and show msg 'This field required'")
    public void  clientlogo3()
    {
    page.locator("xpath=//a[text()='Client Address']").isVisible();
	page.locator("xpath=//label[@id='Client_Addr-error']").isVisible();
	String ExpectedResult = "This field is required.";
	Locator ActualResult = page.locator("xpath=//label[@id='Client_Addr-error']").nth(4);
	Assert.assertEquals(ActualResult, ExpectedResult);
    }*/
    
	/*@Given("user on contact detail page")
	public void contactdetailspage()
	{
		page.locator("xpath=//a[text()='Contact Details']").click();
	}
	
	@When("user enter invalid input")
	public void  contactperson() throws InterruptedException
	{
		page.locator("xpath=//input[@id='ContactPerson']").fill("1234f@");
		Thread.sleep(300);
		//page.locator("xpath=//a[@class='Client-last']").nth(1).click();
		
    }
    @Then("field show msg 'Enter correct input'")
    public void  contactperson2()
    {
    //page.locator("xpath=///a[text()='Contact Details']").isVisible();
	//page.locator("xpath=//label[@id='Client_Addr-error']").isVisible();
	String ExpectedResult = "Enter correct input";
	Locator ActualResult = page.locator("xpath=//h2[text()='Enter correct input']");
	Assert.assertEquals(ActualResult, ExpectedResult);
    }*/
	
	/*@Given("user on contact detail page")
	public void contactdetailspage()
	{
		page.locator("xpath=//a[text()='Contact Details']").click();
	}
	
	@When("user kept field empty click on last and submit")
	public void  contactperson() throws InterruptedException
	{
		page.locator("xpath=//input[@id='ContactPerson']").fill("");
		//Thread.sleep(300);
		page.locator("xpath=//a[@class='Client-last']").nth(2).click();
		page.locator("#btnSaveData").click();
		
    }
    @Then("contact field should be show error msg 'This field required'")
    public void  contactperson2()
    {
    page.locator("xpath=//a[text()='Contact Details']").isVisible();
	//page.locator("xpath=//label[@id='Client_Addr-error']").isVisible();
	String ExpectedResult = "ContactPerson-error";
	Locator ActualResult = page.locator("xpath=//label[@id='ContactPerson-error']");
	Assert.assertEquals(ActualResult, ExpectedResult);
    }*/
    
	@Given("user on contact detail page")
	public void contactdetailspage()
	{
		page.locator("xpath=//a[text()='Contact Details']").click();
	}
	
	@When("user enter 41 character")
	public void  contactperson() throws InterruptedException
	{
		page.locator("xpath=//input[@id='ContactPerson']").fill("");
		//Thread.sleep(300);
		page.locator("xpath=//a[@class='Client-last']").nth(2).click();
		page.locator("#btnSaveData").click();
		
    }
    @Then("field not accept more then 40")
    public void  contactperson2()
    {
    page.locator("xpath=//a[text()='Contact Details']").isVisible();
	//page.locator("xpath=//label[@id='Client_Addr-error']").isVisible();
	String ExpectedResult = "ContactPerson-error";
	Locator ActualResult = page.locator("xpath=//label[@id='ContactPerson-error']");
	Assert.assertEquals(ActualResult, ExpectedResult);
    }
    
	
   
}
