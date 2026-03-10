package stepdefinations;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class gmaillogin {

    @Given("User should create the account on gmail.com")
    public void create_account() {

        System.out.println("User should create the account on gmail");

    }

    @When("launch gmail.com,")
    public void login_steps() {

        System.out.println("Test Steps: user performed all the steps");

    }
    @And("enter email and password,")
    public void login_credential() {
    	System.out.println("rupesh@gmail.com Rupesh123");
    }
    @And("click on login button")
    public void login_btn() {
    	System.out.println("submit");
    }
    @Then("login should be succesful")
    public void login_success() {

        System.out.println("Expected Result : Login Successful");

    }
}
