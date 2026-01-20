package lomtev.dev;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Scope("prototype")
public class TaskContext {
    private String id = UUID.randomUUID().toString();

    public String getId() {
        return id;
    }
}
