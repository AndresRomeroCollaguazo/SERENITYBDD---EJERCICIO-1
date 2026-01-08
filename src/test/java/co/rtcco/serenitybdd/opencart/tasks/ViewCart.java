package co.rtcco.serenitybdd.opencart.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class ViewCart {
    public static Task open() {
        return Tasks.instrumented(ViewCartTask.class);
    }

    public static class ViewCartTask implements Task {
        @Override
        public <T extends net.serenitybdd.screenplay.Actor> void performAs(T actor) {
            actor.attemptsTo(Open.url("https://opencart.abstracta.us/index.php?route=checkout/cart"));
        }
    }

    private ViewCart() {
    }
}
