package co.rtcco.serenitybdd.opencart.tasks;

import co.rtcco.serenitybdd.opencart.ui.CheckoutInfoPage;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import org.openqa.selenium.JavascriptExecutor;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CheckoutInfo {
    public static Task withData(String firstName,
                                String lastName,
                                String email,
                                String telephone,
                                String address,
                                String city,
                                String postcode,
                                String country,
                                String region) {
        return Tasks.instrumented(
                CheckoutInfoTask.class,
                firstName,
                lastName,
                email,
                telephone,
                address,
                city,
                postcode,
                country,
                region
        );
    }

    public static class CheckoutInfoTask implements Task {
        private final String firstName;
        private final String lastName;
        private final String email;
        private final String telephone;
        private final String address;
        private final String city;
        private final String postcode;
        private final String country;
        private final String region;

        public CheckoutInfoTask(String firstName,
                                String lastName,
                                String email,
                                String telephone,
                                String address,
                                String city,
                                String postcode,
                                String country,
                                String region) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.email = email;
            this.telephone = telephone;
            this.address = address;
            this.city = city;
            this.postcode = postcode;
            this.country = country;
            this.region = region;
        }

        @Override
        public <T extends net.serenitybdd.screenplay.Actor> void performAs(T actor) {
            actor.attemptsTo(
                    Open.url("https://opencart.abstracta.us/index.php?route=checkout/checkout")
            );

            ensureGuestCheckoutForm(actor);

            actor.attemptsTo(
                    WaitUntil.the(CheckoutInfoPage.FIRST_NAME, isVisible()).forNoMoreThan(20).seconds(),
                    Enter.theValue(firstName).into(CheckoutInfoPage.FIRST_NAME),
                    Enter.theValue(lastName).into(CheckoutInfoPage.LAST_NAME),
                    Enter.theValue(email).into(CheckoutInfoPage.EMAIL),
                    Enter.theValue(telephone).into(CheckoutInfoPage.TELEPHONE),
                    Enter.theValue(address).into(CheckoutInfoPage.ADDRESS_1),
                    Enter.theValue(city).into(CheckoutInfoPage.CITY),
                    Enter.theValue(postcode).into(CheckoutInfoPage.POSTCODE),
                    SelectFromOptions.byVisibleText(country).from(CheckoutInfoPage.COUNTRY),
                    WaitUntil.the(CheckoutInfoPage.ZONE, isVisible()),
                    SelectFromOptions.byVisibleText(region).from(CheckoutInfoPage.ZONE),
                    Click.on(CheckoutInfoPage.CONTINUE_BILLING)
            );
        }

        private <T extends net.serenitybdd.screenplay.Actor> void ensureGuestCheckoutForm(T actor) {
            if (!(BrowseTheWeb.as(actor).getDriver() instanceof JavascriptExecutor)) {
                return;
            }
            JavascriptExecutor js = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
            long end = System.currentTimeMillis() + 15000;
            while (System.currentTimeMillis() < end) {
                Object hasForm = js.executeScript(
                        "var b=document.getElementById('bitnami-banner'); if(b){b.remove();}"
                                + "var panel=document.getElementById('collapse-payment-address');"
                                + "if(panel){panel.classList.add('in'); panel.style.display='block';}"
                                + "return !!document.querySelector('#input-payment-firstname');"
                );
                if (Boolean.TRUE.equals(hasForm)) {
                    return;
                }
                js.executeScript(
                        "var guest=document.querySelector(\"input[name='account'][value='guest']\");"
                                + "if(guest){guest.click();}"
                                + "var btn=document.getElementById('button-account');"
                                + "if(btn){btn.click();}"
                );
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ignored) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    private CheckoutInfo() {
    }
}
