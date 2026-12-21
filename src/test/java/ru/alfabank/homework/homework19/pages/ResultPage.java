package ru.alfabank.homework.homework19.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

public class ResultPage {

    SelenideElement loginResultText = Selenide.$x("//div[@class='flash success']");
    SelenideElement loginBadResultText = Selenide.$x("//div[@class='flash error']");
    SelenideElement logoutButton = Selenide.$x("//a[@href='/logout']");


    public void assertSuccessText() {
        loginResultText.shouldHave(text("You logged into a secure area!"));
    }

    public void assertFailText() {
        loginBadResultText.shouldHave(text("Your username is invalid!"));
    }

    public void clickLogoutButton() {
        logoutButton.shouldBe(visible);
        logoutButton.click();
    }

}
