package de.sconto.stepDefinitions;

import com.codeborne.selenide.Selenide;
import de.sconto.pages.HomePage;
import de.sconto.pages.ItemPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddingToCartSteps {
    ItemPage item;
    HomePage homePage;


    @When("User selects the first category")
    public void select_category(){
        homePage = Selenide.page(HomePage.class);
        homePage.clickOnCategoryName("1");

    }

    @And("User selects the first item from list")
    public void select_an_item(){
        item = Selenide.page(ItemPage.class);
        item.selectAnItem();
    }

    @And("User clicks on In den Warenkorb button")
    public void add_item_into_cart(){
        item.click_on_Warenkorb_btn();
    }

    @And("User enters his Postleitzahl in required field")
    public void provide_Postleitzahl(){
        item.enterPostleitzahl("13507");

    }

    @Then("User verifies the item is added into his cart")
    public void verify_item_is_added(){
        item.getItemTitleInCart();
    }

}
