package example.wikipedia.utils

import io.appium.java_client.android.AndroidDriver
import org.openqa.selenium.By
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

class Waits(private val driver: AndroidDriver) {
    private val wait = WebDriverWait(driver, Duration.ofSeconds(12))

    fun visible(locator: By) = wait.until(ExpectedConditions.visibilityOfElementLocated(locator))
    fun clickable(locator: By) = wait.until(ExpectedConditions.elementToBeClickable(locator))

    fun exists(locator: By, timeoutSec: Long = 4): Boolean {
        val short = WebDriverWait(driver, Duration.ofSeconds(timeoutSec))
        return try { short.until(ExpectedConditions.presenceOfElementLocated(locator)); true }
        catch (_: Exception) { false }
    }

    fun notExists(locator: By, timeoutSec: Long = 4): Boolean {
        val short = WebDriverWait(driver, Duration.ofSeconds(timeoutSec))
        return try { short.until(ExpectedConditions.invisibilityOfElementLocated(locator)); true }
        catch (_: Exception) { false }
    }
}
