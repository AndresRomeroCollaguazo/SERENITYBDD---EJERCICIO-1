package co.rtcco.serenitybdd.opencart;

import co.rtcco.serenitybdd.opencart.questions.OrderConfirmationText;
import co.rtcco.serenitybdd.opencart.tasks.AddProducts;
import co.rtcco.serenitybdd.opencart.tasks.CheckoutInfo;
import co.rtcco.serenitybdd.opencart.tasks.FinishCheckout;
import co.rtcco.serenitybdd.opencart.tasks.ViewCart;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

@ExtendWith(SerenityJUnit5Extension.class)
public class CheckoutFlowE2ETest {

    @net.serenitybdd.annotations.Managed(driver = "chrome")
    WebDriver browser;

    private Actor shopper;

    @BeforeEach
    void setUp() {
        shopper = Actor.named("Shopper");
        shopper.can(BrowseTheWeb.with(browser));
    }

    @Test
    @Timeout(120)
    void should_complete_purchase_flow() {
        shopper.attemptsTo(
                Open.url("https://opencart.abstracta.us/"),
                AddProducts.toCart("43", "40"),
                ViewCart.open(),
                CheckoutInfo.withData(
                        "Andres",
                        "Romero",
                        "andres.romero@example.com",
                        "3001234567",
                        "123 Main St",
                        "Los Angeles",
                        "90001",
                        "United States",
                        "California"
                ),
                FinishCheckout.complete()
        );

        shopper.should(
                seeThat("confirmation message", OrderConfirmationText.value(), equalTo("Your order has been placed!"))
        );
    }
}
