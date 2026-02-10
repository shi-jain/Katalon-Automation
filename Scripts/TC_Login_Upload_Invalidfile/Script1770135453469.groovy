import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.navigateToUrl('https://dev.firmsdata.com/')

WebUI.setText(findTestObject('DashboardPage/Page_Login/input_Enter registered email'), 'shikha.jain@firmsdata.com')

WebUI.click(findTestObject('DashboardPage/Page_Login/input_Enter password'))

WebUI.setEncryptedText(findTestObject('DashboardPage/Page_Login/input_Enter password'), 'WNvZoYeiR1ZYKtRihAja6Q==')

WebUI.click(findTestObject('DashboardPage/Page_Login/span_SUBMIT'))

WebUI.click(findTestObject('DashboardPage/Page_Login/img_workspace-logo'))

WebUI.click(findTestObject('DashboardPage/Page_Files/h2_Upload'))

WebUI.click(findTestObject('DashboardPage/Page_Files/div_Upload file(s)'))

//String filePath = 'C:\\Users\\Lenovo\\Desktop\\Testo.pdf'
//TestObject dropArea = findTestObject('DashboardPage/Page_Files/div_DropArea')
//WebUI.uploadFile(dropArea, filePath)
//WebUI.click(findTestObject('DashboardPage/Page_Files/div_DropArea'))
// Call Robot-based upload
CustomKeywords.'customkeywords.FileUploadHelper.selectFileFromWindow'('DataSet.jmx')

//WebUI.setText(findTestObject('DashboardPage/Page_Files/input_file-picker'), 'C:\\Users\\Lenovo\\Desktop\\Testo.pdf')
not_run: WebUI.click(findTestObject('DashboardPage/Page_Files/input_'))

//WebUI.uploadFile(findTestObject('DashboardPage/File_page/inp_FileUpload'), 'C:\\Users\\Lenovo\\Desktop\\Testo.pdf')
not_run: WebUI.click(findTestObject('DashboardPage/Page_Files/button_Upload'))

not_run: WebUI.click(findTestObject('DashboardPage/Page_Files/button_Done'))

WebUI.waitForElementVisible(findTestObject('DashboardPage/Page_Files/invaliduploadtoaster'), 2)

WebUI.waitForElementPresent(findTestObject('DashboardPage/Page_Files/invaliduploadtoaster'), 1)

WebUI.click(findTestObject('DashboardPage/Page_Files/img_nav-menu-icon'))

