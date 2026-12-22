package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import shop.Cart;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartSteps {

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    @ParameterType("\\$?([0-9]+\\.[0-9]{2})")
    public Double money(String amount) {
        return Double.parseDouble(amount);
    }

    @Given("the customer has an empty shopping cart")
    public void theCustomerHasAnEmptyShoppingCart() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    @When("the customer adds {int} {string} to the cart")
    public void theCustomerAddsToTheCart(Integer quantity, String item) {
        world.cart.addItem(item, quantity);
    }

    @When("the customer adds these items")
    public void theCustomerAddsTheseItems(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            String item = row.get("item");
            int quantity = Integer.parseInt(row.get("quantity"));
            world.cart.addItem(item, quantity);
        }
    }

    @When("the customer tries to add {int} {string} to the cart")
    public void theCustomerTriesToAddToTheCart(Integer quantity, String item) {
        try {
            world.cart.addItem(item, quantity);
        } catch (Exception e) {
            world.caughtException = e;
        }
    }

    @When("the customer removes {string} from the cart")
    public void theCustomerRemovesFromTheCart(String item) {
        world.cart.removeItem(item);
    }

    @When("the customer applies discount code {string}")
    public void theCustomerAppliesDiscountCode(String code) {
        try {
            world.cart.applyDiscountCode(code);
        } catch (Exception e) {
            world.caughtException = e;
        }
    }

    @Then("the cart should contain {int} {string}")
    public void theCartShouldContain(Integer expectedQuantity, String item) {
        assertEquals(expectedQuantity, world.cart.getItemQuantity(item));
    }

    @Then("the cart should not contain {string}")
    public void theCartShouldNotContain(String item) {
        assertFalse(world.cart.containsItem(item));
    }

    @Then("the cart subtotal should be {money}")
    public void theCartSubtotalShouldBe(Double expectedSubtotal) {
        assertEquals(expectedSubtotal, world.cart.getSubtotal(), 0.001);
    }

    @Then("the discounted subtotal should be {money}")
    public void theDiscountedSubtotalShouldBe(Double expectedDiscountedSubtotal) {
        assertEquals(expectedDiscountedSubtotal, world.cart.getDiscountedSubtotal(), 0.001);
    }

    @Then("the cart should be empty")
    public void theCartShouldBeEmpty() {
        assertTrue(world.cart.isEmpty());
    }

    @Then("shipping should be {money}")
    public void shippingShouldBe(Double expectedShipping) {
        assertEquals(expectedShipping, world.cart.getShipping(), 0.001);
    }

    @Then("an error should occur with message {string}")
    public void anErrorShouldOccurWithMessage(String expectedMessage) {
        assertNotNull(world.caughtException, "Expected an exception to be thrown, but none occurred");
        assertEquals(expectedMessage, world.caughtException.getMessage());
    }
}