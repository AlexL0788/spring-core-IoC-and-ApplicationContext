package lomtev.dev;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

@Service
public class JobRunnerSecondVersion {

    private final ObjectProvider<TaskContext> taskContextProvider;

    public JobRunnerSecondVersion(ObjectProvider<TaskContext> taskContextProvider) {
        this.taskContextProvider = taskContextProvider;
    }

    public void runOnce() {
        TaskContext taskContext = taskContextProvider.getObject();
        System.out.println(taskContext.getId());
    }
}
