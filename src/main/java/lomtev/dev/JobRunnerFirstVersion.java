package lomtev.dev;

import org.springframework.stereotype.Service;

@Service
public class JobRunnerFirstVersion {

    private final TaskContext taskContext;

    public JobRunnerFirstVersion(TaskContext taskContext) {
        this.taskContext = taskContext;
    }

    public void runOnce() {
        System.out.println(taskContext.getId());
    }
}
