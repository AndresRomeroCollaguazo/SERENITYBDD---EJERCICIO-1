package co.rtcco.serenitybdd.opencart.ui;

import net.serenitybdd.screenplay.targets.Target;

public class HomePage {
    public static final Target PRODUCT_GRID = Target.the("product grid")
            .locatedBy("div.product-layout");

    public static Target addToCartButtonFor(String productName) {
        return Target.the("add to cart button for " + productName)
                .locatedBy("//div[contains(@class,'product-thumb')]//a[normalize-space()='" + productName
                        + "']/ancestor::div[contains(@class,'product-thumb')]//button[contains(@onclick,'cart.add')]");
    }

    public static final Target SHOPPING_CART_LINK = Target.the("shopping cart link")
            .locatedBy("//a[contains(@href,'route=checkout/cart') and normalize-space()='Shopping Cart']");

    private HomePage() {
    }
}
