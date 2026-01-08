package co.rtcco.serenitybdd.opencart.ui;

import net.serenitybdd.screenplay.targets.Target;

public class CheckoutInfoPage {
    public static final Target GUEST_CHECKOUT = Target.the("guest checkout option")
            .locatedBy("input[name='account'][value='guest']");

    public static final Target CONTINUE_ACCOUNT = Target.the("continue account button")
            .locatedBy("#button-account");

    public static final Target FIRST_NAME = Target.the("first name field")
            .locatedBy("#input-payment-firstname");

    public static final Target LAST_NAME = Target.the("last name field")
            .locatedBy("#input-payment-lastname");

    public static final Target EMAIL = Target.the("email field")
            .locatedBy("#input-payment-email");

    public static final Target TELEPHONE = Target.the("telephone field")
            .locatedBy("#input-payment-telephone");

    public static final Target ADDRESS_1 = Target.the("address line 1 field")
            .locatedBy("#input-payment-address-1");

    public static final Target CITY = Target.the("city field")
            .locatedBy("#input-payment-city");

    public static final Target POSTCODE = Target.the("postcode field")
            .locatedBy("#input-payment-postcode");

    public static final Target COUNTRY = Target.the("country select")
            .locatedBy("#input-payment-country");

    public static final Target ZONE = Target.the("region select")
            .locatedBy("#input-payment-zone");

    public static final Target CONTINUE_BILLING = Target.the("continue billing button")
            .locatedBy("//*[@id='button-guest' or @id='button-payment-address']");

    private CheckoutInfoPage() {
    }
}
