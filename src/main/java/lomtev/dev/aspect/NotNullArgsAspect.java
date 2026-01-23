package lomtev.dev.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import lomtev.dev.service.annotation.NotNullArgs;

@Component
@Aspect
public class NotNullArgsAspect {

    @Around("@annotation(notNullArgs)")
    public Object nullArgsCheck(ProceedingJoinPoint proceedingJoinPoint, NotNullArgs notNullArgs) throws Throwable {
        Object[] args = proceedingJoinPoint.getArgs();
        String methodName = proceedingJoinPoint.getSignature().getName();

        for (int i = 0; i < args.length; i++) {
            if (args[i] == null) {
                throw new IllegalArgumentException(methodName + " " + "arg[" + i + "] is null");
            }
        }

        return proceedingJoinPoint.proceed(args);
    }
}
