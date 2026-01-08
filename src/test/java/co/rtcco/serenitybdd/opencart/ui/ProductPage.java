package co.rtcco.serenitybdd.opencart.ui;

import net.serenitybdd.screenplay.targets.Target;

public class ProductPage {
    public static final Target ADD_TO_CART = Target.the("add to cart button")
            .locatedBy("#button-cart");

    public static final Target CART_TOTAL = Target.the("cart total")
            .locatedBy("#cart-total");

    private ProductPage() {
    }
}
