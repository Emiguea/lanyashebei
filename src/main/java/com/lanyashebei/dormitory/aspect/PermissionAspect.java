package com.lanyashebei.dormitory.aspect;

import com.lanyashebei.dormitory.annotation.RequiresManagePermission;
import com.lanyashebei.dormitory.util.SecurityUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Aspect
@Component
@Order(1)
public class PermissionAspect {

    private static final Logger logger = LoggerFactory.getLogger(PermissionAspect.class);

    @Around("@annotation(com.lanyashebei.dormitory.annotation.RequiresManagePermission)")
    public Object checkManagePermission(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        RequiresManagePermission annotation = method.getAnnotation(RequiresManagePermission.class);
        
        String message = annotation.message();
        if (annotation.value() != null && !annotation.value().isEmpty()) {
            message = annotation.value();
        }
        
        if (!SecurityUtils.canManageAllData()) {
            String username = SecurityUtils.getCurrentUsername();
            logger.warn("权限校验失败: 用户 {} 尝试执行需要管理权限的操作: {}", 
                    username != null ? username : "匿名用户",
                    method.getName());
            throw new AccessDeniedException(message);
        }
        
        logger.debug("权限校验通过: 用户 {} 执行方法 {}", 
                SecurityUtils.getCurrentUsername(),
                method.getName());
        
        return joinPoint.proceed();
    }

    @Around("@within(com.lanyashebei.dormitory.annotation.RequiresManagePermission)")
    public Object checkClassLevelManagePermission(ProceedingJoinPoint joinPoint) throws Throwable {
        Class<?> targetClass = joinPoint.getTarget().getClass();
        RequiresManagePermission annotation = targetClass.getAnnotation(RequiresManagePermission.class);
        
        if (annotation == null) {
            return joinPoint.proceed();
        }
        
        if (!SecurityUtils.canManageAllData()) {
            String username = SecurityUtils.getCurrentUsername();
            logger.warn("权限校验失败: 用户 {} 尝试访问需要管理权限的类: {}", 
                    username != null ? username : "匿名用户",
                    targetClass.getSimpleName());
            throw new AccessDeniedException(annotation.message());
        }
        
        return joinPoint.proceed();
    }
}
