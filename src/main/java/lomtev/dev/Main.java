package lomtev.dev;

import lomtev.dev.config.AppConfig;
import lomtev.dev.service.printer.GreetingPrinterConstructor;
import lomtev.dev.service.printer.GreetingPrinterField;
import lomtev.dev.service.printer.GreetingPrinterSetter;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        GreetingPrinterConstructor greetingPrinterConstructor = context.getBean(GreetingPrinterConstructor.class);
        GreetingPrinterField greetingPrinterField = context.getBean(GreetingPrinterField.class);
        GreetingPrinterSetter greetingPrinterSetter = context.getBean(GreetingPrinterSetter.class);

        greetingPrinterConstructor.print("Pasha");
        greetingPrinterField.print("Pasha");
        greetingPrinterSetter.print("Pasha");

        context.close();
    }
}
