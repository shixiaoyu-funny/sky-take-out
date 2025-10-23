package com.sky.context;

public class GetBasedInfo {
    //定义一个ThreadLocal变量，等着其他线程过来访问并存储数据
    public static ThreadLocal<Long> threadLocal=new ThreadLocal<>();
    //向当前线程中存储数据
    public static void setCurrentId(Long id){
        threadLocal.set(id);
    }
    //从当前线程中取值
    public static Long getCurrentId(){
        return threadLocal.get();
    }
    //清除当前线程中ThreadLocal中存储的值（必须设置这个方法并进行调用，否则可能会内存泄漏）
    public static void removeCurrentId(){
        threadLocal.remove();
    }
}
