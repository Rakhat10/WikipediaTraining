package example.wikipedia.pages

import io.appium.java_client.AppiumBy
import io.appium.java_client.android.AndroidDriver
import org.openqa.selenium.By
import example.wikipedia.utils.Waits

class MainPage(private val driver: AndroidDriver) {
    private val waits = Waits(driver)

    private val moreTabCandidates = listOf(
        By.id("org.wikipedia:id/nav_tab_more"),
        AppiumBy.accessibilityId("More"),
        AppiumBy.accessibilityId("Ещё"),
        AppiumBy.androidUIAutomator("new UiSelector().textContains(\"More\")"),
        AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Ещё\")")
    )

    private val loginItemCandidates = listOf(
        By.id("org.wikipedia:id/nav_item_login"),
        AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Log in\")"),
        AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Войти\")")
    )

    private val logoutPrefCandidates = listOf(
        By.id("org.wikipedia:id/view_preference_logout"),
        AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Log out\")"),
        AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Выйти\")")
    )

    private fun clickFirst(cands: List<By>): Boolean {
        for (c in cands) {
            if (waits.exists(c, 2)) { driver.findElement(c).click(); return true }
        }
        return false
    }

    fun openMoreTab() {
        if (!clickFirst(moreTabCandidates)) {
            val overflow = listOf(
                By.id("org.wikipedia:id/menu_overflow_button"),
                AppiumBy.accessibilityId("More options")
            )
            if (!clickFirst(overflow)) throw IllegalStateException("Cannot open 'More' tab/menu")
        }
    }

    fun openLoginFromMore() {
        openMoreTab()
        if (!clickFirst(loginItemCandidates)) {
            val settings = listOf(
                By.id("org.wikipedia:id/menu_settings"),
                AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Settings\")"),
                AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Настройки\")")
            )
            clickFirst(settings)
            if (!clickFirst(loginItemCandidates)) {
                throw IllegalStateException("Login entry not found in More/Settings")
            }
        }
    }

    fun isLoggedIn(): Boolean {
        openMoreTab()
        val present = clickFirst(logoutPrefCandidates)
        if (present) driver.navigate().back()
        return present
    }
}
