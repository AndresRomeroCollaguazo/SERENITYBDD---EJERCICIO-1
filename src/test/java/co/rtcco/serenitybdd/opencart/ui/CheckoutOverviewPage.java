package co.rtcco.serenitybdd.opencart.ui;

import net.serenitybdd.screenplay.targets.Target;

public class CheckoutOverviewPage {
    public static final Target CONTINUE_SHIPPING = Target.the("continue shipping method button")
            .locatedBy("#button-shipping-method");

    public static final Target PAYMENT_AGREE = Target.the("agree to terms checkbox")
            .locatedBy("input[name='agree']");

    public static final Target CONTINUE_PAYMENT = Target.the("continue payment method button")
            .locatedBy("#button-payment-method");

    public static final Target CONFIRM_BUTTON = Target.the("confirm order button")
            .locatedBy("#button-confirm");

    private CheckoutOverviewPage() {
    }
}
