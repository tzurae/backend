package com.cymetrics.webcomponents.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ApplicationServiceLogAspect {

    public static final Logger log = LoggerFactory.getLogger(ApplicationServiceLogAspect.class);

    @Around("execution(* com.cymetrics..*.service.impl..*.*(..))")
    public Object recordTimeLog(ProceedingJoinPoint joinPoint) throws Throwable {
        log.info("====== Start executing {}.{} ======",
                joinPoint.getTarget().getClass(),
                joinPoint.getSignature().getName());

        long begin = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();
        long takeTime = end - begin;

        if (takeTime > 3000) {
            log.error("====== Execution finished, time consumed: {} milliseconds ======", takeTime);
        } else if (takeTime > 2000) {
            log.warn("====== Execution finished, time consumed: {} milliseconds ======", takeTime);
        } else {
            log.info("====== Execution finished, time consumed: {} milliseconds ======", takeTime);
        }
        return result;
    }

}
