package homework.homework19;

import homework.homework19.pages.AuthenticationPage;
import homework.homework19.pages.MainPage;
import homework.homework19.pages.ResultPage;
import org.junit.jupiter.api.Test;

public class TasteOfUi extends BaseTest {


    @Test
    public void successfulAuthorization() {

        //тест главной страницы
        MainPage mainPage = new MainPage();
        mainPage.clickAuthenticationButton();

        //Тест страницы ввода пароля
        AuthenticationPage authenticationPage = new AuthenticationPage();
        authenticationPage.assertLoginComponent();
        authenticationPage.enterCorrectLogin();
        authenticationPage.enterCorrectPassword();
        authenticationPage.clickLoginButton();

        //Тест страницы успешного входа
        ResultPage resultPage = new ResultPage();
        resultPage.assertSuccessText();
        resultPage.clickLogoutButton();

        //Тест успешного выхода
        authenticationPage.assertLoginComponent();
    }

    @Test
    public void unsuccessfulAuthorization() {
        //тест главной страницы
        MainPage mainPage = new MainPage();
        mainPage.clickAuthenticationButton();

        //Тест страницы ввода пароля
        AuthenticationPage authenticationPage = new AuthenticationPage();
        authenticationPage.assertElementalSeleniumComponent();
        authenticationPage.enterIncorrectLogin();
        authenticationPage.enterIncorrectPassword();
        authenticationPage.clickLoginButton();

        //Тест страницы ytуспешного входа
        ResultPage resultPage = new ResultPage();
        resultPage.assertFailText();
    }
}
