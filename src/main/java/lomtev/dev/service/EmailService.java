package lomtev.dev.service;

import lomtev.dev.service.annotation.NotNullArgs;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @NotNullArgs
    public void sendEmailTimes(String text, Integer times) {
        for (int i = 0; i < times; i++) {
            System.out.println("Email with text " + text + " was sent");
        }
    }

    public String prepareEmail(String text, String from, String to) {
        return "Email from " + from + " to " + to + "\n" + text;
    }
}
