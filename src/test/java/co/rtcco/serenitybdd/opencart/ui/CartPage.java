package co.rtcco.serenitybdd.opencart.ui;

import net.serenitybdd.screenplay.targets.Target;

public class CartPage {
    public static final Target CART_CONTENTS = Target.the("cart contents container")
            .locatedBy("#content");

    public static final Target CHECKOUT_BUTTON = Target.the("checkout button")
            .locatedBy("//a[contains(@href,'route=checkout/checkout') and contains(@class,'btn')]");

    private CartPage() {
    }
}
