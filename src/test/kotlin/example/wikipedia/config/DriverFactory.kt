package example.wikipedia.config

import io.appium.java_client.android.AndroidDriver
import io.appium.java_client.android.options.UiAutomator2Options
import java.net.URL
import java.time.Duration

object DriverFactory {
    fun create(): AndroidDriver {
        val appPath   = System.getProperty("app.path", "apps/org.wikipedia_50540.apk")
        val serverUrl = System.getProperty("appium.url", "http://127.0.0.1:4723")
        val device    = System.getProperty("deviceName", "Android Emulator")

        val options = UiAutomator2Options()
            .setPlatformName("Android")
            .setAutomationName("UiAutomator2")
            .setDeviceName(device)
            .setApp(appPath)
            .setAppPackage("org.wikipedia")
            .setAppActivity("org.wikipedia.main.MainActivity")
            .setAutoGrantPermissions(true)
            .amend("newCommandTimeout", 180)

        val driver = AndroidDriver(URL(serverUrl), options)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2))
        return driver
    }
}
