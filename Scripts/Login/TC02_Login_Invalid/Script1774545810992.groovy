import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

int timeout = GlobalVariable.waitTimeout as int

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl(GlobalVariable.baseUrl)
WebUI.waitForPageLoad(timeout)

WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/input_Username_username'), timeout)
WebUI.setText(findTestObject('Page_OrangeHRM/input_Username_username'), GlobalVariable.username)
WebUI.setText(findTestObject('Page_OrangeHRM/input_Password_password'), GlobalVariable.wrongPassword)
WebUI.click(findTestObject('Page_OrangeHRM/button_Login'))

WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/text_InvalidCredentials'), timeout)
String actualError = WebUI.getText(findTestObject('Page_OrangeHRM/text_InvalidCredentials')).trim()
WebUI.verifyMatch(actualError, 'Invalid credentials', false)

WebUI.takeScreenshot()
WebUI.closeBrowser()