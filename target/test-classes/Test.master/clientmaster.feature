Feature: Client master
Scenario:verify client master
Given user on masterdropdown
When user click on Clint Master 
And user click on create clint 
Then create client visibal

#Given user is on client page 
#When user on company code and verify company name,clientcode
#And user on client name,ownership,clientwebsite
#And user on clint logo click and select file and click next
#Then user should navigate next page client address page

#Given user in Client Address page
#When user add pincode & State
#Then address1,address2,village,district,city,&country should be autofill
#When user address page click next
#Then navigate to next page visible

#Given user in contact Details page
#When user add contact details name,mobstdcode,mobno,land1std,land1no,land2std,land2no,land3std,land3no,email
#Then user navigate next page 
#Given user in owner details page
#When fname,designation,mobno1,dateforposition,father-husban,pan,Email,ReaponsibleType
#And lname,DIN,ResidentalAddress,PTEC code,gender,birtdate,isprimary

#And click on row button Add Row & click Remove Row and click next
#Then successfully Registration detail 1 display


#Given user on Registration detail 1
#When user on shop act no checkbox click and enter number,date & choosefile
#And user on shop act copy no checkbox click and enter copy number,date & choosefile
#And user on ESIC Code No checkbox click and enter number,date & choosefile
#And user on PF Code No checkbox click and enter number,date & choosefile
#And user on PT Code No checkbox click and enter number,date & choosefile
 #And user on Welfare Fund No checkbox click and enter number,date & choosefile
 #And user on Service Tax No checkbox click and enter number,date & choosefile
 #And user on TIN No checkbox click and enter number,date & choosefile
 #And user on PAN Card No checkbox click and enter number,date & choosefile
 #And user on LIN No checkbox click and enter number,date & choosefile
 #And click on next button
 #Then user successfully save details and navigate to next page 
 
 
# Given user on Registration detail2 page
#When user verify GST no autogenerate,enter Documentno,dateResistration & upload
# And user click Gst row and fill 
 #And user add row click & delete
 #And click next button 
 #Then verify navigate to next page authority page
 
 
 #Given user on authority page
 #When user click select all option
 #And click next login details
 #Then user navigate successfully login page
 
 
#Given user on login page
#When user on login page select date,EmployeId,Prefix,Handleby
#And user click on credential details enter user id,password & re-confirmed password
#And click submit
#Then user successfully submit then navigate to first page



# Negative Testing

 
#client details
#company code

#Given user on companycode
#When user didnt select option click on last button and submit
#Then page navigate to Client details page show msg companycode field 'This field required'


#clientNAme
#Given user on client name field
#When user enter 51 alphabet-numeber-symbol
#Then client name field should not accept more than 50
#2nd error

#Given user on client name field
#When user put empty field click on last button and submit
#Then show error msg on clientName'This field is required'



#ownershipType
#Given user is on ownership type field
#When user not select ownership type option 
#Then show msg on owner fiels 'This field mandatory'
 
#client website 
#Given user on client website field
#When user fill invalid url
#Then show error msg on client website filed 'please enter valid URL'

#next click invalid url 
#Given user on clientwebsite field 
#When user fill invalid url and click next field or next button
#Then should be show error msg like 'Enter Correct URL'

#ClientLogo
#Given user on choose file
#When  user choose pdf file
#Then field should be show erroe msg 'Only image formats are allowed'


#2rd error empty submit
#Given user on choose file field
#When user not choose file &nclick last button and submit
#Then should be show error msg 'This field required'


# 2nd page client adresss
#Given user in Client Address page
#When user enter invalid pin code using alpha,symbol
#Then pincode field should not accept and show msg 'This field required'

#Given user in ClientAddress page
#When user not fill pin code 
#Then pincode field empty and submit should not accept and show msg 'This field required'


#3rd page contact details
#Given user on contact detail page
#When user enter invalid input
#Then field show msg 'Enter correct input'

#2nd
#Given user on contact detail page
#When user kept field empty click on last and submit
#Then contact field should be show error msg 'This field required'

#3rd
Given user on contact detail page
When user enter 41 character 
Then field not accept more then 40

