package lomtev.dev;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext("lomtev.dev");

        JobRunnerFirstVersion jobRunnerFirstVersion = context.getBean(JobRunnerFirstVersion.class);
        JobRunnerSecondVersion jobRunnerSecondVersion = context.getBean(JobRunnerSecondVersion.class);

        jobRunnerFirstVersion.runOnce();
        jobRunnerFirstVersion.runOnce();
        jobRunnerFirstVersion.runOnce();

        System.out.println("------------------------------------");

        jobRunnerSecondVersion.runOnce();
        jobRunnerSecondVersion.runOnce();
        jobRunnerSecondVersion.runOnce();
    }
}
