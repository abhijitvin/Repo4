package StepDefinations;

import Tester.UserLoginBase;
import io.cucumber.java.en.*;

public class UserLoginStepDef {
public static UserLoginBase base=new UserLoginBase();



    @Given("User navigates to the valid {string}")
    public void user_navigates_to_the_valid(String url) throws Exception {
        // Write code here that turns the phrase above into concrete actions
        base.NavigateToLoginPage(url);
    }

    @When("User enters the {string} and {string}")
    public void user_enters_the_and(String username, String password) throws Exception {
        base.LoginVerify(username, password);
        base.scrollDownTillItem();
    }

    @Then("User should be able to see the homepage")
    public void user_should_be_able_to_see_the_homepage() {
        System.out.println("Homepage");
    }
}
