package steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import shop.Cart;

public class Hooks {

    private final World world;

    public Hooks(World world) {
        this.world = world;
    }

    @Before
    public void setUp() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    @After
    public void tearDown() {
        world.cart = null;
        world.caughtException = null;
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            String message = "Step failed in scenario: " + scenario.getName();
            System.out.println(message);
            scenario.log(message);
        }
    }
}