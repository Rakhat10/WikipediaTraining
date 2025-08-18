package example.wikipedia.tests

import example.wikipedia.config.DriverFactory
import io.appium.java_client.android.AndroidDriver
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import example.wikipedia.pages.*

open class BaseTest {
    protected lateinit var driver: AndroidDriver
    protected lateinit var onboarding: OnboardingPage
    protected lateinit var mainPage: MainPage
    protected lateinit var loginPage: LoginPage

    @BeforeEach
    fun setup() {
        driver = DriverFactory.create()
        onboarding = OnboardingPage(driver)
        mainPage   = MainPage(driver)
        loginPage  = LoginPage(driver)
        onboarding.skipIfShown()
    }

    @AfterEach
    fun tearDown() {
        if (::driver.isInitialized) driver.quit()
    }
}
