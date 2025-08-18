package example.wikipedia.tests

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Assumptions.assumeTrue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

class LoginTests : BaseTest() {

    @Test
    @DisplayName("Неверные учётные данные → отображается ошибка")
    fun invalidLogin_ShowsError() {
        mainPage.openLoginFromMore()
        loginPage.login("not_a_real_user_123", "wrong_password_456")
        assertThat(loginPage.errorVisible()).isTrue()
    }

    @Test
    @DisplayName("Кнопка логина неактивна, пока оба поля пустые")
    fun loginButton_Disabled_Until_BothFieldsFilled() {
        mainPage.openLoginFromMore()
        assertThat(loginPage.isLoginButtonEnabled()).isFalse()
    }

    @Test
    @DisplayName("Валидный логин: успех или запрос 2FA (если включён)")
    fun validLogin_Succeeds_Or_TwoFA() {
        val user = System.getenv("WIKI_USERNAME") ?: System.getProperty("WIKI_USERNAME")
        val pass = System.getenv("WIKI_PASSWORD") ?: System.getProperty("WIKI_PASSWORD")
        assumeTrue(!user.isNullOrBlank() && !pass.isNullOrBlank(),
            "Передай WIKI_USERNAME/WIKI_PASSWORD через env или -D")

        mainPage.openLoginFromMore()
        loginPage.login(user!!, pass!!)

        val passed = loginPage.twoFaVisible() || mainPage.isLoggedIn()
        assertThat(passed).isTrue()
    }
}
