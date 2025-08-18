package example.wikipedia.pages

import io.appium.java_client.android.AndroidDriver
import org.openqa.selenium.By
import example.wikipedia.utils.Waits

class LoginPage(private val driver: AndroidDriver) {
    private val waits = Waits(driver)

    private val usernameField = By.id("org.wikipedia:id/login_username_text")
    private val passwordField = By.id("org.wikipedia:id/login_password_input")
    private val loginButton   = By.id("org.wikipedia:id/login_button")
    private val errorView     = By.id("org.wikipedia:id/view_login_error")
    private val twoFaText     = By.id("org.wikipedia:id/login_2fa_text")

    fun fillUsername(username: String) { waits.visible(usernameField).sendKeys(username) }
    fun fillPassword(password: String) { waits.visible(passwordField).sendKeys(password) }
    fun submit() { waits.clickable(loginButton).click() }

    fun isLoginButtonEnabled(): Boolean =
        try { driver.findElement(loginButton).isEnabled } catch (_: Exception) { false }

    fun errorVisible(): Boolean = waits.exists(errorView, 6)
    fun twoFaVisible(): Boolean  = waits.exists(twoFaText, 6)

    fun login(username: String, password: String) {
        fillUsername(username)
        fillPassword(password)
        submit()
    }
}
