package lomtev.dev.service;

import lomtev.dev.config.properties.PlannerProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PlannerService {
    private final boolean enabled;
    private final PlannerProperties plannerProperties;

    public PlannerService(
            @Value("${planner.enabled:false}") boolean enabled,
            PlannerProperties plannerProperties
    ) {
        this.enabled = enabled;
        this.plannerProperties = plannerProperties;
    }

    public void printConfig() {
        System.out.println(
                "Planner properties:\n" +
                "enabled = " + enabled + "\n" +
                "default-duration = " + plannerProperties.getDuration() + "\n" +
                "batch-size = " + plannerProperties.getBatchSize()

        );
    }
}
