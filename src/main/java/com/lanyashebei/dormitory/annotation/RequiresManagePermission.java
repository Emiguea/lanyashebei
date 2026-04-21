package com.lanyashebei.dormitory.annotation;

import java.lang.annotation.*;

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RequiresManagePermission {
    
    String value() default "";
    
    String message() default "您没有权限执行此操作";
}
