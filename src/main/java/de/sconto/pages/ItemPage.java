package de.sconto.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static java.time.Duration.ofSeconds;

public class ItemPage {
    public String title;

    public ItemPage selectAnItem() {
        $(".sc-715y0-1.btpjbf>li:nth-child(2)").click();
        return Selenide.page(this);
    }

    public void click_on_Warenkorb_btn() {
        title = $x("//h1[@data-testid ='productFullName']").getText();
        System.out.println("title = " + title);
        $(".sc-14ehfs5-0.dYmTOV").click();
    }

    public void enterPostleitzahl(String number) {
        SelenideElement overlay = $x("//dialog[@aria-label='Liefern wir zu Ihnen?' and @open]")
                .shouldBe(visible, ofSeconds(10));

        $("dialog[aria-describedby='Delivery information Overlay']").shouldBe(visible);
        $("#zipCode").setValue(number);
        $x("//div[@data-testid='overlayContent']//button[normalize-space(.)='In den Warenkorb']").click();


        $(".sc-1gok8r3-3.behjUS").shouldBe(visible);

        $x("//button[@data-testid='cartOverlayToCartButton' and text()='Zum Warenkorb']").click();


    }

    public SelenideElement getItemTitleInCart() {
        return $(".cartEntry__articleName").shouldHave(text(title));

    }
}
