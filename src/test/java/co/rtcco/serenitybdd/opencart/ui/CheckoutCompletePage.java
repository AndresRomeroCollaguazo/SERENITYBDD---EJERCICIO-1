package co.rtcco.serenitybdd.opencart.ui;

import net.serenitybdd.screenplay.targets.Target;

public class CheckoutCompletePage {
    public static final Target CONFIRMATION_MESSAGE = Target.the("order confirmation message")
            .locatedBy("#content h1");

    private CheckoutCompletePage() {
    }
}
