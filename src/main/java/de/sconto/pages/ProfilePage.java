package de.sconto.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class ProfilePage {

    public SelenideElement verifyUserName(String surName) {
        return $(".titleHeadline").shouldHave(text(surName));
    }
}
