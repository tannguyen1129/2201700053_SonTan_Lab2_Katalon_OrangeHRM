import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

int timeout = GlobalVariable.waitTimeout as int

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl(GlobalVariable.baseUrl)

WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/input_Username_username'), timeout)
WebUI.setText(findTestObject('Page_OrangeHRM/input_Username_username'), GlobalVariable.username)
WebUI.setText(findTestObject('Page_OrangeHRM/input_Password_password'), GlobalVariable.password)
WebUI.click(findTestObject('Page_OrangeHRM/button_Login'))

WebUI.delay(3)
WebUI.takeScreenshot()
WebUI.closeBrowser()