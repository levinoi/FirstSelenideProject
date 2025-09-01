package de.sconto.stepDefinitions;

import com.codeborne.selenide.Selenide;
import de.sconto.pages.HomePage;
import de.sconto.pages.LoginPage;
import de.sconto.pages.ProfilePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class LoginSteps {
    HomePage homePage;
    LoginPage loginPage;
    ProfilePage profilePage;

    @Given("User is on Home Page")
    public void is_on_Homepage(){
        homePage = open("https://www.sconto.de", HomePage.class);
        getWebDriver().manage().window().maximize();
        homePage.acceptCookies();
    }

    @When("User clicks on Login icon")
    public void click_on_login_icon(){
        homePage.clickOnLoginIcon();
    }

    @And("User enters valid data")
    public void enter_valid_data(){
        loginPage = Selenide.page(LoginPage.class);
        loginPage.enterData("levina.av@gmail.com","Qwert123$");
    }

    @And("User clicks on Anmelden button")
    public void click_onAnmelden(){
        loginPage.clickOnAnmelden();
    }

    @And("User clicks on User status")
    public void click_on_user_status(){
        homePage = Selenide.page(HomePage.class);
        homePage.clickOnUserStatus();
    }

    @Then("User verifies his name is displayed")
    public void verify_userName(){
        profilePage = Selenide.page(ProfilePage.class);
        profilePage.verifyUserName("Kitty Mitty");
    }
}
