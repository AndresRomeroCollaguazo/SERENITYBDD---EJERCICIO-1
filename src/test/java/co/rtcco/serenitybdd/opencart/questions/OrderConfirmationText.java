package co.rtcco.serenitybdd.opencart.questions;

import co.rtcco.serenitybdd.opencart.ui.CheckoutCompletePage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class OrderConfirmationText {
    public static Question<String> value() {
        return Text.of(CheckoutCompletePage.CONFIRMATION_MESSAGE).asString();
    }

    private OrderConfirmationText() {
    }
}
