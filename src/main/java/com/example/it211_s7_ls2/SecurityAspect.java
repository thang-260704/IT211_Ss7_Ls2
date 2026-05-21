package com.example.it211_s7_ls2;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    private String currentUserRole = "VIP";

    @Before("execution(* com.example.it211_s7_ls2.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {

        String methodName = joinPoint.getSignature().getName();

        if (!"ADMIN".equals(currentUserRole)) {
            throw new RuntimeException(
                    "ACCESS DENIED: User không có quyền gọi phương thức " + methodName
            );
        }
    }
}