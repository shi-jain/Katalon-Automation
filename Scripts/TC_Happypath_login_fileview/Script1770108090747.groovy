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

WebUI.setText(findTestObject('Page_Login/input_Enter registered email'), GlobalVariable.username)

WebUI.click(findTestObject('Page_Login/input_Enter password'))

WebUI.setText(findTestObject('Page_Login/input_Enter password'), GlobalVariable.password)

WebUI.click(findTestObject('Page_Login/span_SUBMIT'))

not_run: WebUI.click(findTestObject('Page_Login/button_Force Login'))

WebUI.click(findTestObject('Page_Login/img_workspace-logo'))

WebUI.click(findTestObject('Page_Files/span_cdk-describedby-message-ng-1-40'))

WebUI.click(findTestObject('LoginPage/btn_logout'))

WebUI.closeBrowser()

