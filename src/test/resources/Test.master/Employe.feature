Feature: Employee master 
Scenario: verify Employee master
 Given User on master dropdown
 When user click on Employee master
 And user click on create employe
 Then create Employe visible
 # 1st page create employe
 Given user is on Enter employee information
 When user select company code,client code & branch code,Employe id
 And user fill Firstname,Father-HusbandName
 And user select Father-Husband Name dropdown,Surname
 And  user enter dateofbirth
 Then user enter birthdate age should autofiled
 And ueser select marital status,select Gender 
 And user click submit & click next
Then user should successfully submit navigate to 4th page

Given user is on residental address
When user fill emailidprimary,emailidother,mobstdcode,mobilenoprimary,mobstd2,mobilenoother,stdland,landno
And user on fill current address1,address2,taluka,city,district,state,country,pincode
And user click perment address checkbox all address field autogenerate
And user is on 2nd page submit 
Then all Adress field succusessfully save and nvigate to 4th page

Given user on contact detail pageQualifications Details
When user fill Qualification,Passing Year,Percentage,Qualification Type
And user Add row,delete,submit
Then user submit and navigate to next page details page

Given user on general details page
When user fill joining date,adharno,designation,nameasperAdhar,relavingdate,fathernameasperadhar
And relavingreson,referredby select blacklistcheckbox,blacklistby,date,blacklistreason
And select pan checkbox,enter pancardno,datebirthper pan card & submit
Then submit successfully page navigate to salary heads page

Given user on policy detail page
When user click medical policy fill policyno,amount,policypremium,mainuhid,stardate,enddate,insuranceagency,add row,Delete
And user enter WC policy fill policyno,amount,policypremium,mainuhid,stardate,enddate,insuranceagency,add row,delete
And user submit the page
Then user navigate to salary heads page

#Given user click salary heads page
#When user slect salrytype,select templet,applytemplet,save and submit
#Then user navigate login page

Given user on login page
When select photo,select sign,select cv,select adhar,select pan,select cancel cheque,select licence,enter pass,recofirm and submit
