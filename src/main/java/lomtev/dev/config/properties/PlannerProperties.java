package lomtev.dev.config.properties;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PlannerProperties {
    private final int duration;
    private final int batchSize;

    public PlannerProperties(
            @Value("${planner.default-duration}") int duration,
            @Value("${planner.batch-size}") int batchSize
    ) {
        this.duration = duration;
        this.batchSize = batchSize;
    }

    public int getDuration() {
        return duration;
    }

    public int getBatchSize() {
        return batchSize;
    }
}
