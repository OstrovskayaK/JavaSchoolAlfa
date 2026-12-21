package ru.alfabank.homework.homework19.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

public class AuthenticationPage {

    SelenideElement pageTitle = Selenide.$x("//div[@class='example']");
    SelenideElement inputFieldUsername = Selenide.$x("//input[@id='username']");
    SelenideElement inputFieldPassword = Selenide.$x("//input[@id='password']");
    SelenideElement loginButton = Selenide.$x("//button[@class='radius']");
    SelenideElement elementalSeleniumLink = Selenide.$x("//a[contains(text(), 'Elemental Selenium')]");

    public void assertLoginComponent(){
        pageTitle.shouldHave(text("Login Page"));
    }

    public void assertElementalSeleniumComponent(){
        elementalSeleniumLink.shouldBe(visible);
    }

    public void enterCorrectLogin(){
        inputFieldUsername.click();
        inputFieldUsername.setValue("tomsmith");
    }
    public void enterCorrectPassword(){
        inputFieldPassword.click();
        inputFieldPassword.setValue("SuperSecretPassword!");
    }

    public void enterIncorrectLogin(){
        inputFieldUsername.setValue("admin");
    }
    public void enterIncorrectPassword() {
        inputFieldPassword.click();
        inputFieldPassword.setValue("1234");
    }

    public void clickLoginButton(){
        loginButton.click();
    }
}
