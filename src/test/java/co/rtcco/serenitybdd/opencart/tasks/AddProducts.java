package co.rtcco.serenitybdd.opencart.tasks;

import co.rtcco.serenitybdd.opencart.ui.ProductPage;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.Arrays;
import java.util.List;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AddProducts {
    public static Task toCart(String... productIds) {
        return Tasks.instrumented(AddProductsTask.class, Arrays.asList(productIds));
    }

    public static class AddProductsTask implements Task {
        private final List<String> productIds;

        public AddProductsTask(List<String> productIds) {
            this.productIds = productIds;
        }

        @Override
        public <T extends net.serenitybdd.screenplay.Actor> void performAs(T actor) {
            int expectedCount = 1;
            for (String productId : productIds) {
                actor.attemptsTo(
                        Open.url("https://opencart.abstracta.us/index.php?route=product/product&product_id=" + productId),
                        WaitUntil.the(ProductPage.ADD_TO_CART, isVisible()).forNoMoreThan(15).seconds(),
                        Click.on(ProductPage.ADD_TO_CART),
                        WaitUntil.the(ProductPage.CART_TOTAL, containsText(expectedCount + " item(s)"))
                                .forNoMoreThan(10).seconds()
                );
                expectedCount++;
            }
        }
    }

    private AddProducts() {
    }
}
