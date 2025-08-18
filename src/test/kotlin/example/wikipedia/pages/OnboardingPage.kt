package example.wikipedia.pages

import io.appium.java_client.AppiumBy
import io.appium.java_client.android.AndroidDriver
import org.openqa.selenium.By
import example.wikipedia.utils.Waits

class OnboardingPage(private val driver: AndroidDriver) {
    private val waits = Waits(driver)

    private val skipCandidates = listOf(
        By.id("org.wikipedia:id/fragment_onboarding_skip_button"),
        AppiumBy.accessibilityId("Skip"),
        AppiumBy.accessibilityId("Пропустить")
    )
    private val nextCandidates = listOf(
        By.id("org.wikipedia:id/fragment_onboarding_forward_button"),
        AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Next\")"),
        AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Далее\")")
    )
    private val doneCandidates = listOf(
        By.id("org.wikipedia:id/fragment_onboarding_done_button"),
        AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Done\")"),
        AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Готово\")")
    )

    private fun clickIfPresent(cands: List<By>): Boolean {
        for (c in cands) {
            if (waits.exists(c)) { driver.findElement(c).click(); return true }
        }
        return false
    }

    fun skipIfShown() {
        if (clickIfPresent(skipCandidates)) return
        var guard = 0
        while (guard++ < 6) {
            if (clickIfPresent(doneCandidates)) return
            if (!clickIfPresent(nextCandidates)) break
        }
    }
}
