package lomtev.dev;

import lomtev.dev.service.EmailService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("lomtev.dev");
        EmailService emailService = context.getBean(EmailService.class);

        emailService.sendEmailTimes("Important message", null);

        context.close();
    }
}
