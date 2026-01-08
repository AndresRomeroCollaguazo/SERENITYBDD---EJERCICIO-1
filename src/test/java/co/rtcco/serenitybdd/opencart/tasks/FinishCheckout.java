package co.rtcco.serenitybdd.opencart.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.JavascriptExecutor;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import co.rtcco.serenitybdd.opencart.ui.CheckoutCompletePage;
import co.rtcco.serenitybdd.opencart.ui.CheckoutOverviewPage;

public class FinishCheckout {
    public static Task complete() {
        return Tasks.instrumented(FinishCheckoutTask.class);
    }

    public static class FinishCheckoutTask implements Task {
        @Override
        public <T extends net.serenitybdd.screenplay.Actor> void performAs(T actor) {
            actor.attemptsTo(
                    WaitUntil.the(CheckoutOverviewPage.CONTINUE_SHIPPING, isVisible()).forNoMoreThan(20).seconds(),
                    Scroll.to(CheckoutOverviewPage.CONTINUE_SHIPPING),
                    WaitUntil.the(CheckoutOverviewPage.CONTINUE_SHIPPING, isClickable()),
                    Click.on(CheckoutOverviewPage.CONTINUE_SHIPPING)
            );

            if (!CheckoutOverviewPage.PAYMENT_AGREE.resolveAllFor(actor).isEmpty()) {
                actor.attemptsTo(Click.on(CheckoutOverviewPage.PAYMENT_AGREE));
            }

            if (BrowseTheWeb.as(actor).getDriver() instanceof JavascriptExecutor) {
                ((JavascriptExecutor) BrowseTheWeb.as(actor).getDriver()).executeScript(
                        "var agree=document.querySelector(\"input[name='agree']\");"
                                + "if(agree){agree.checked=true;}"
                );
            }

            actor.attemptsTo(
                    WaitUntil.the(CheckoutOverviewPage.CONTINUE_PAYMENT, isVisible()).forNoMoreThan(20).seconds(),
                    Click.on(CheckoutOverviewPage.CONTINUE_PAYMENT),
                    WaitUntil.the(CheckoutOverviewPage.CONFIRM_BUTTON, isPresent()).forNoMoreThan(30).seconds(),
                    Scroll.to(CheckoutOverviewPage.CONFIRM_BUTTON),
                    WaitUntil.the(CheckoutOverviewPage.CONFIRM_BUTTON, isClickable()),
                    Click.on(CheckoutOverviewPage.CONFIRM_BUTTON),
                    WaitUntil.the(CheckoutCompletePage.CONFIRMATION_MESSAGE, isVisible()).forNoMoreThan(15).seconds()
            );
        }
    }

    private FinishCheckout() {
    }
}
