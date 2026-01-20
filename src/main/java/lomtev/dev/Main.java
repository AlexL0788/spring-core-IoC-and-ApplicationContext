package lomtev.dev;

import lomtev.dev.service.PlannerService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("lomtev.dev");

        PlannerService plannerService = context.getBean(PlannerService.class);

        plannerService.printConfig();

        context.close();
    }
}
