package com.sanh.ecommerce.aop;

import org.aspectj.lang.reflect.MethodSignature;
import java.lang.reflect.Method;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.sanh.ecommerce.models.LogKeeper;
import com.sanh.ecommerce.repositories.LogKeeperRepository;
import com.sanh.ecommerce.utils.JwtUtils;
import com.sanh.ecommerce.utils.LogActivity;

import lombok.RequiredArgsConstructor;

@Aspect
@Component
@RequiredArgsConstructor
public class LogActivityAspect {
    private final LogKeeperRepository logKeeperRepository;
   

    @Around("@annotation(LogActivity)")
    public Object logActivity(ProceedingJoinPoint jointPoint) throws Throwable{
        //get data from annotation
        MethodSignature methodSignature = (MethodSignature) jointPoint.getSignature();
        Method  method = methodSignature.getMethod();
        LogActivity annotation = method.getAnnotation(LogActivity.class);


        //get user from security context
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication != null ? authentication.getName() : "Anonymous";
        String userId = JwtUtils.getCurrentUserId().orElse("not found user id");

        //create log Object
        LogKeeper log = new LogKeeper();
        log.setId(userId);
        log.setUsername(username);
        log.setActivityType(annotation.activityType());
        log.setDescription(annotation.description());
        log.setTimestamp(java.time.LocalDateTime.now());

        logKeeperRepository.save(log);

        return jointPoint.proceed();
    }
    
}
