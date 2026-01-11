package lomtev.dev.config;

import lomtev.dev.service.UserMessagePrinter;
import lomtev.dev.service.UserMessageService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public UserMessageService userMessageService() {
        return new UserMessageService();
    }

    @Bean
    public UserMessagePrinter userMessagePrinter(UserMessageService userMessageService) {
        return new UserMessagePrinter(userMessageService);
    }
}