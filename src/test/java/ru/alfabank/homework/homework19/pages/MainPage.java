package ru.alfabank.homework.homework19.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class MainPage {

    SelenideElement formAuthenticationButton = Selenide.$x("//a[@href ='/login']");

    public void clickAuthenticationButton(){
        formAuthenticationButton.click();
    }

}
