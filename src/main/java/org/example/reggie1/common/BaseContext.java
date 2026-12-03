package org.example.reggie1.common;

/**
 * 基于ThreadLocal封装工具类，保存当前登录用户ID
 */
public class BaseContext {
    private static ThreadLocal<Long> threadLocal = new ThreadLocal<>();

    /**
     * 设置当前登录id
     */
    public static void setCurrentId(Long id){
        threadLocal.set(id);
    }

    /**
     * 获取当前登录id
     */
    public static Long getCurrentId(){
        return threadLocal.get();
    }

    /**
     * 清除，防止内存泄漏
     */
    public static void remove(){
        threadLocal.remove();
    }
}

