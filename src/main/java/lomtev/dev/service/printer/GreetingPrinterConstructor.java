package lomtev.dev.service.printer;

import lomtev.dev.service.GreetingService;
import org.springframework.stereotype.Service;

@Service
public class GreetingPrinterConstructor {
    private final GreetingService greetingService;

    public GreetingPrinterConstructor(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    public void print(String name) {
        System.out.println(greetingService.greet(name));
    }
}
