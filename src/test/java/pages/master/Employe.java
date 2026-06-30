package pages.master;

import java.nio.file.Paths;
import java.text.SimpleDateFormat;

import com.github.javafaker.Faker;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

import io.cucumber.java.af.Wanneer;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.TestData;

public class Employe {
	
	
	Browser browser;
	Page page;

	public void setup2()
	{
		browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(300));
		page=browser.newPage();
		page.navigate(TestData.LoginUrl);
		page.locator("#CompanyUserId").fill(TestData.UserId);
		page.locator("#CompanyPassword").fill(TestData.Password);
		page.locator("#btnLogin").click();
		page.navigate(TestData.HomeUrl);
		
	}
	
	@Given("User on master dropdown")
	public void masterlist()
	{
		setup2();
		page.locator("xpath=//a[text()='Master']").click();
	}
	@When("user click on Employee master")
	public void employeemaster()
	{
	page.getByText(" Employee  Master").click();
	}
	@And("user click on create employe")
	public void createemploye()
	{
	page.getByText(" Create Employee ")	.click();
	}
	@Then("create Employe visible")
	public void pageopen()
	{
	PlaywrightAssertions.assertThat(page.locator("xpath=//p[text()='Enter Employee Information ']")).isVisible();	
	}
	@Given("user is on Enter employee information")
	public void  Employeinfo()
	{
		page.locator("xpath=//label[text()='Company Code:']").isVisible();
	}
	@When("user select company code,client code & branch code,Employe id")
	public void  Employeinfo1()
	{
		page.locator("#s2id_CompanyCode").click();
		page.locator("#s2id_autogen1_search").fill("2000 TATA MOTORS LTD");
		page.locator("#select2-results-1").click();
		
		page.locator("#s2id_ClientCode").click();
		page.locator("#s2id_autogen2_search").fill("2001-TATA MOTORS LTD CVBU");
		page.locator("#select2-results-2").click();
		
		
		//PlaywrightAssertions.assertThat(page.locator("xpath=//input[@id='EmployeeCode']")).not().isEmpty();
		
	}
	@And("user fill Firstname,Father-HusbandName")
	public void  Employeinfo2()
	{
		page.locator("xpath=//input[@id='FirstName']").fill(new Faker().name().firstName());
		page.locator("xpath=//input[@id='MiddleName']").fill(new Faker().name().nameWithMiddle());
		
	}
	@And("user select Father-Husband Name dropdown,Surname")
	public void  Employeinfo3()
	{
		page.locator("xpath=//select[@id='Relation']").selectOption("Father");
		page.locator("xpath=//input[@id='SurName']").fill(new Faker().name().lastName());
		
	}
	@And("user enter dateofbirth")
	public void  Employeinfo4()
	{
		page.locator("#DateOfBirth").fill(new SimpleDateFormat("dd/MM/yyyy").format(new Faker().date().birthday(18, 60)));
		
	}
	@Then("user enter birthdate age should autofiled")
	public void  Employeinfo5()
	{
		PlaywrightAssertions.assertThat(page.locator("xpath=//input[@id='Age']")).isVisible();
		
	}
	@And("ueser select marital status,select Gender")
	public void  Employeinfo6()
	{
		page.locator("#MaritalStatus").selectOption("Un-Married");
		page.locator("xpath=//input[@value='Female']").click();
		
		
	}
	@And("user click submit & click next")
	public void  Employeinfo7()
	{
		page.locator("xpath=//input[@id='btnSubmit']").first().click();
	
		
	}
	@Then("user should successfully submit navigate to 4th page")
	public void nextresidental()
	{
		page.locator("xpath=//p[text()='Enter Employee Residential Address ']").isVisible();
	}
	@Given("user is on residental address")
	public void residental()
	{
		page.locator("xpath=//a[text()='Residential Address']").click();
		page.getByText("Enter Employee Residential Address ").isVisible();
	}
	@When("user fill emailidprimary,emailidother,mobstdcode,mobilenoprimary,mobstd2,mobilenoother,stdland,landno")
	public void residental1()
	{
		page.locator("#Contact_EmailIdOfficial").fill(new Faker().name().firstName()+"@gmail.com");
		page.locator("#Contact_EmailIdPersonal").fill(new Faker().name().firstName()+"@gmail.com");
		Faker faker = new Faker();
		String number =faker.numerify("##########");
		page.locator("#Contact_MobileOfficial_std_code").fill("+91");
		page.locator("#Contact_MobileOfficial").fill(number);
		page.locator("#Contact_MobilePersonal_std_code").fill("+91");
		page.locator("#Contact_MobilePersonal").fill(number);
		page.locator("#Contact_LandLine_No_1_std_code").fill("201");
		page.locator("xpath=//input[@id='Contact_LandLine_No_1']").fill(number);
		
	}
	@And("user on fill current address1,address2,taluka,city,district,state,country,pincode")
	public void residental2()
	{
		page.locator("xpath=//input[@id='CurrentAddress_AddressLine1']").fill(new Faker().address().fullAddress());
		page.locator("xpath=//input[@id='CurrentAddress_AddressLine2']").fill(new Faker().address().fullAddress());
		page.locator("xpath=//input[@id='CurrentAddress_Village_Taluka']").fill(new Faker().address().streetAddress());
		page.locator("xpath=//input[@id='CurrentAddress_City']").fill(new Faker().address().city());
		page.locator("xpath=//input[@id='CurrentAddress_District']").fill(new Faker().address().streetAddress());
		page.locator("xpath=//select[@id='CurrentAddress_State']").selectOption("Maharashtra");
		page.locator("xpath=//input[@id='CurrentAddress_Country']").fill(new Faker().address().country());
		Faker faker = new Faker();
		String pincode = faker.numerify("######");
		page.locator("#CurrentAddress_Pincode").fill(pincode);
		
	}
	@And("user click perment address checkbox all address field autogenerate")
	public void residental3()
	{
		page.locator("#cb").check();
	}
	@And("user is on 2nd page submit")
	public void residental4()
	{
		page.locator("#btnSubmit").nth(1).click();
	}
    @Then("all Adress field succusessfully save and nvigate to 4th page")
    public void residental5()
    {
    	page.getByText("Enter General Information ").isVisible();
    }
    @Given("user on contact detail pageQualifications Details")
    public void qualification()
    {
    	page.getByText("Qualifications Details").click();
    	page.getByText("Enter Qualification Details").isVisible();
    }
    @When("user fill Qualification,Passing Year,Percentage,Qualification Type")
    public void qualification1()
    {
    	page.locator("xpath=//input[@data-bind='value: Course, uniqueName: true']").fill("Graduated");
    	page.getByPlaceholder("Passing Year").fill("Jun/2025");
    	page.locator("xpath=//input[@data-bind='value: Percentage, uniqueName: true']").fill("72");
    	page.locator("xpath=//input[@data-bind='value: Type, uniqueName: true']").fill("bcs IT");
    }
    @And("user Add row,delete,submit")
    public void qualification2()
    {
    	page.locator("xpath=//button[@data-bind='click: addCourse']").click();
    	page.locator("xpath=//span[@class='glyphicon glyphicon-trash']").first().click();
    	page.locator("#btnSubmit").nth(2).click();
    }
    @Then("user submit and navigate to next page details page")
    public void qualification3()
    {
    	page.getByText("Enter General Information ").isVisible();
    }
    @Given("user on general details page")
    public void General()
    {
    	page.getByText("General Details").click();
    	page.getByText("Enter General Information ").isVisible();
    }
    @When("user fill joining date,adharno,designation,nameasperAdhar,relavingdate,fathernameasperadhar")
    public void genral1()
    {
    	page.locator("xpath=//input[@id='GeneralInfo_JoiningDate']").fill("27/12/2006");
    	page.locator("xpath=//input[@id='GeneralInfo_AdharId']").fill("913415631278");
    	page.locator("xpath=//input[@id='GeneralInfo_Designation']").fill("tester");
    	page.locator("xpath=//input[@id='GeneralInfo_AdharName']").fill(new Faker().name().fullName());
    	page.locator("xpath=//input[@id='GeneralInfo_ReleavingDate']").fill("27/12/2021");
    	page.locator("xpath=//input[@id='GeneralInfo_AdharFatherName']").fill(new Faker().name().fullName());
    	
    	
    }
    @And("relavingreson,referredby select blacklistcheckbox,blacklistby,date,blacklistreason")
    public void general2()
    {
    	page.locator("#GeneralInfo_ReasonCode").selectOption("Left Service");
    	page.locator("xpath=//input[@id='GeneralInfo_ReleavingReason']").fill("no");
    	page.locator("xpath=//input[@id='ReferredBy']").fill(new Faker().name().fullName());
    	page.locator("xpath=//input[@id='chkBlackList']").check();
    	page.locator("xpath=//input[@id='GeneralInfo_BlackListBy']").fill(new Faker().name().fullName());
    	page.locator("xpath=//input[@id='GeneralInfo_BlackListDate']").fill("27/03/2024");
    	page.locator("xpath=//input[@id='GeneralInfo_BlackListReason']").fill("no");
    	
    	
    }
    @And("select pan checkbox,enter pancardno,datebirthper pan card & submit")
    public void general3()
    {
    	page.locator("xpath=//input[@id='chkPANCard']").check();
    	page.locator("xpath=//input[@id='GeneralInfo_PanCardNo']").fill("Gifpr9975R");
    	page.locator("xpath=//input[@id='GeneralInfo_PanCardDate']").fill("27/06/2004");
    	page.locator("#btnSubmit").nth(3).click();
    }
    @Then("submit successfully page navigate to salary heads page")
    public void general4()
    {
    page.locator("xpath=//a[text()='Salary Heads']").isVisible();
    }
    @Given("user on policy detail page")
    public void policy()
    {
    	page.getByText("Policy's Details").click();
    }
    @When("user click medical policy fill policyno,amount,policypremium,mainuhid,stardate,enddate,insuranceagency,add row,Delete")
    public void policy2()
    {
    	page.locator("xpath=//input[@id='cbIfApplicable']").check();
    	Faker faker =new Faker();
    	String number = faker.numerify("POL######");
    	page.locator("xpath=//input[@placeholder='Policy No.']").fill(number);
    	page.locator("xpath=//input[@name='ko_unique_14']").fill("100000");
    	page.locator("xpath=//input[@name='ko_unique_15']").fill("2000");
    	Faker faker1 =new Faker();
    	String UHid = faker1.numerify("UH#######");
    	page.locator("xpath=//input[@name='ko_unique_16']").fill(UHid);
    	page.locator("xpath=//input[@name='ko_unique_17']").fill("1/04/2022");
    	page.locator("xpath=//input[@name='ko_unique_18']").fill("21/12/2027");
    	page.locator("xpath=//input[@name='ko_unique_19']").fill(new Faker().name().firstName());
    	page.locator("xpath=//span[@class='glyphicon glyphicon-plus']").nth(1).click();
    	page.locator("xpath=//span[@class='glyphicon glyphicon-trash']").nth(2).click();
    }
    @And("user enter WC policy fill policyno,amount,policypremium,mainuhid,stardate,enddate,insuranceagency,add row,delete")
    public void policy3()
    {
    	page.locator("xpath=//input[@id='cbIfApplicable_WCPolicy']").check();
    	Faker faker =new Faker();
    	String number = faker.numerify("POL######");
    	page.locator("xpath=//input[@placeholder='Policy No']").fill(number);
    	page.locator("xpath=//input[@name='ko_unique_21']").fill("100000");
    	page.locator("xpath=//input[@name='ko_unique_22']").fill("2000");
    	Faker faker1 =new Faker();
    	String UHid = faker1.numerify("UH#######");
    	page.locator("xpath=//input[@name='ko_unique_23']").fill(UHid);
    	page.locator("xpath=//input[@name='ko_unique_24']").fill("1/01/2020");
    	page.locator("xpath=//input[@name='ko_unique_25']").fill("27/12/2029");
    	page.locator("xpath=//input[@name='ko_unique_26']").fill(new Faker().name().firstName());
    	page.locator("xpath=//span[@class='glyphicon glyphicon-plus']").nth(2).click();
    	page.locator("xpath=//span[@class='glyphicon glyphicon-trash']").nth(3).click();
    }
    @And("user submit the page")
    public void policy4()
    {    
    	page.locator("#btnSubmit").nth(4).click();
    }
    @Then("user navigate to salary heads page")
    public void policy5()
    {
    	page.locator("xpath=//a[text()='Salary Heads']").isVisible();
    }
   /* @Given("user click salary heads page")
    public void salary()
    {
    	page.locator("xpath=//a[text()='Salary Heads']").click();
    }
    @When("user slect salrytype,select templet,applytemplet,save and submit")
    public void salary1() throws InterruptedException
    {
    	page.locator("xpath=//select[@id='SalaryType']").selectOption("Monthly(M)");
    	page.locator("xpath=//select[@id='ddlSelectTemp']").selectOption("2000-Salary aplicable Tick");
    	//page.locator("#ApplyTemplate").click();
    	page.locator("#btnSubmit").nth(5).click();
 
    }
    @Then("user navigate login page")
    public void login()
    {
    	page.locator("xpath=//a[text()='Document / Login']").isVisible();
    	
    }*/
    @Given("user on login page")
    public void login1()
    {
    	page.locator("xpath=//a[text()='Document / Login']").click();
    }
    @When("select photo,select sign,select cv,select adhar,select pan,select cancel cheque,select licence,enter pass,recofirm and submit")
    public void login2()
    {
    	page.locator("xpath=//input[@name='Photo']").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
    	page.locator("xpath=//input[@name='Sign']").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
    	page.locator("xpath=//input[@name='CV']").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Karina\\dummy.pdf"));
    	page.locator("xpath=//input[@name='Adhar']").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
    	page.locator("xpath=//input[@name='PAN']").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
    	page.locator("xpath=//input[@name='CancelCheque']").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
      	page.locator("xpath=//input[@name='DrivingLicence']").setInputFiles(Paths.get("C:\\Users\\Revati\\OneDrive\\Pictures\\Screenshots\\page.png"));
      	page.locator("xpath=//input[@id='Password']").fill("Karina2712");
      	page.locator("xpath=//input[@id='ConfirmPassword']").fill("Karina2712");
      	page.locator("#btnSubmit").last().click();
    }
    
}
