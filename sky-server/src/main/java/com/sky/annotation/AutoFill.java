package com.sky.annotation;

import com.sky.enumeration.OperationType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 自动填充
 */
@Target(ElementType.METHOD)
/**
 * 自定义注解，用于标识需要进行自动填充的方法
 * 该注解通常用于标记那些需要自动填充某些字段（如创建时间、更新时间等）的方法
 */
@Retention(RetentionPolicy.RUNTIME)
public @interface AutoFill {
    /**
     * 操作类型
     * @return
     */
    OperationType value();
}
