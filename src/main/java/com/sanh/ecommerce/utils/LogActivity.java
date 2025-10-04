package com.sanh.ecommerce.utils;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)//use on methods
@Retention(RetentionPolicy.RUNTIME)//available at runtime
public @interface LogActivity {
    String activityType();
    String description() default "";
    
}
