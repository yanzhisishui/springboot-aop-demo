///*
// * Decompiled with CFR.
// *
// * Could not load the following classes:
// *  com.syc.springaidemo.aspect.UserService
// */
//package com.syc.springaidemo.aspect;
//
//import com.syc.springaidemo.aspect.UserService;
//import java.lang.reflect.Method;
//import java.lang.reflect.UndeclaredThrowableException;
//import org.aopalliance.aop.Advice;
//import org.springframework.aop.Advisor;
//import org.springframework.aop.SpringProxy;
//import org.springframework.aop.TargetClassAware;
//import org.springframework.aop.TargetSource;
//import org.springframework.aop.framework.Advised;
//import org.springframework.aop.framework.AopConfigException;
//import org.springframework.cglib.core.ReflectUtils;
//import org.springframework.cglib.core.Signature;
//import org.springframework.cglib.proxy.Callback;
//import org.springframework.cglib.proxy.Dispatcher;
//import org.springframework.cglib.proxy.Factory;
//import org.springframework.cglib.proxy.MethodInterceptor;
//import org.springframework.cglib.proxy.MethodProxy;
//import org.springframework.cglib.proxy.NoOp;
//
//public class UserService$$SpringCGLIB$$0 extends UserService implements SpringProxy, Advised, Factory {
//    private boolean CGLIB$BOUND;
//    public static Object CGLIB$FACTORY_DATA;
//    private static final ThreadLocal CGLIB$THREAD_CALLBACKS;
//    private static final Callback[] CGLIB$STATIC_CALLBACKS;
//    private MethodInterceptor CGLIB$CALLBACK_0;
//    private MethodInterceptor CGLIB$CALLBACK_1;
//    private NoOp CGLIB$CALLBACK_2;
//    private Dispatcher CGLIB$CALLBACK_3;
//    private Dispatcher CGLIB$CALLBACK_4;
//    private MethodInterceptor CGLIB$CALLBACK_5;
//    private MethodInterceptor CGLIB$CALLBACK_6;
//    private static Object CGLIB$CALLBACK_FILTER;
//    private static final Method CGLIB$test1$0$Method;
//    private static final MethodProxy CGLIB$test1$0$Proxy;
//    private static final Object[] CGLIB$emptyArgs;
//    private static final Method CGLIB$equals$1$Method;
//    private static final MethodProxy CGLIB$equals$1$Proxy;
//    private static final Method CGLIB$toString$2$Method;
//    private static final MethodProxy CGLIB$toString$2$Proxy;
//    private static final Method CGLIB$hashCode$3$Method;
//    private static final MethodProxy CGLIB$hashCode$3$Proxy;
//    private static final Method CGLIB$clone$4$Method;
//    private static final MethodProxy CGLIB$clone$4$Proxy;
//
//    static void CGLIB$STATICHOOK7() {
//        CGLIB$THREAD_CALLBACKS = new ThreadLocal();
//        CGLIB$emptyArgs = new Object[0];
//        Class<?> clazz = Class.forName("com.syc.springaidemo.aspect.UserService$$SpringCGLIB$$0");
//        Class<?> clazz2 = Class.forName("java.lang.Object");
//        Method[] methodArray = ReflectUtils.findMethods(new String[]{"equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "clone", "()Ljava/lang/Object;"}, clazz2.getDeclaredMethods());
//        CGLIB$equals$1$Method = methodArray[0];
//        CGLIB$equals$1$Proxy = MethodProxy.create(clazz2, clazz, "(Ljava/lang/Object;)Z", "equals", "CGLIB$equals$1");
//        CGLIB$toString$2$Method = methodArray[1];
//        CGLIB$toString$2$Proxy = MethodProxy.create(clazz2, clazz, "()Ljava/lang/String;", "toString", "CGLIB$toString$2");
//        CGLIB$hashCode$3$Method = methodArray[2];
//        CGLIB$hashCode$3$Proxy = MethodProxy.create(clazz2, clazz, "()I", "hashCode", "CGLIB$hashCode$3");
//        CGLIB$clone$4$Method = methodArray[3];
//        CGLIB$clone$4$Proxy = MethodProxy.create(clazz2, clazz, "()Ljava/lang/Object;", "clone", "CGLIB$clone$4");
//        clazz2 = Class.forName("com.syc.springaidemo.aspect.UserService");
//        CGLIB$test1$0$Method = ReflectUtils.findMethods(new String[]{"test1", "()V"}, clazz2.getDeclaredMethods())[0];
//        CGLIB$test1$0$Proxy = MethodProxy.create(clazz2, clazz, "()V", "test1", "CGLIB$test1$0");
//    }
//
//    final void CGLIB$test1$0() {
//        super.test1();
//    }
//
//    public final void test1() {
//        try {
//            MethodInterceptor methodInterceptor = this.CGLIB$CALLBACK_0;
//            if (methodInterceptor == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                methodInterceptor = this.CGLIB$CALLBACK_0;
//            }
//            if (methodInterceptor != null) {
//                Object object = methodInterceptor.intercept(this, CGLIB$test1$0$Method, CGLIB$emptyArgs, CGLIB$test1$0$Proxy);
//                return;
//            }
//            super.test1();
//            return;
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    final boolean CGLIB$equals$1(Object object) {
//        return super.equals(object);
//    }
//
//    public final boolean equals(Object object) {
//        try {
//            MethodInterceptor methodInterceptor = this.CGLIB$CALLBACK_5;
//            if (methodInterceptor == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                methodInterceptor = this.CGLIB$CALLBACK_5;
//            }
//            if (methodInterceptor != null) {
//                Object object2 = methodInterceptor.intercept(this, CGLIB$equals$1$Method, new Object[]{object}, CGLIB$equals$1$Proxy);
//                return object2 == null ? false : (Boolean)object2;
//            }
//            return super.equals(object);
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    final String CGLIB$toString$2() {
//        return super.toString();
//    }
//
//    public final String toString() {
//        try {
//            MethodInterceptor methodInterceptor = this.CGLIB$CALLBACK_0;
//            if (methodInterceptor == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                methodInterceptor = this.CGLIB$CALLBACK_0;
//            }
//            if (methodInterceptor != null) {
//                return (String)methodInterceptor.intercept(this, CGLIB$toString$2$Method, CGLIB$emptyArgs, CGLIB$toString$2$Proxy);
//            }
//            return super.toString();
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    final int CGLIB$hashCode$3() {
//        return super.hashCode();
//    }
//
//    public final int hashCode() {
//        try {
//            MethodInterceptor methodInterceptor = this.CGLIB$CALLBACK_6;
//            if (methodInterceptor == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                methodInterceptor = this.CGLIB$CALLBACK_6;
//            }
//            if (methodInterceptor != null) {
//                Object object = methodInterceptor.intercept(this, CGLIB$hashCode$3$Method, CGLIB$emptyArgs, CGLIB$hashCode$3$Proxy);
//                return object == null ? 0 : ((Number)object).intValue();
//            }
//            return super.hashCode();
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    final Object CGLIB$clone$4() throws CloneNotSupportedException {
//        return super.clone();
//    }
//
//    protected final Object clone() throws CloneNotSupportedException {
//        try {
//            MethodInterceptor methodInterceptor = this.CGLIB$CALLBACK_0;
//            if (methodInterceptor == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                methodInterceptor = this.CGLIB$CALLBACK_0;
//            }
//            if (methodInterceptor != null) {
//                return methodInterceptor.intercept(this, CGLIB$clone$4$Method, CGLIB$emptyArgs, CGLIB$clone$4$Proxy);
//            }
//            return super.clone();
//        }
//        catch (CloneNotSupportedException | Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    public static MethodProxy CGLIB$findMethodProxy(Signature signature) {
//        String string = ((Object)signature).toString();
//        switch (string.hashCode()) {
//            case -1147892426: {
//                if (!string.equals("test1()V")) break;
//                return CGLIB$test1$0$Proxy;
//            }
//            case -508378822: {
//                if (!string.equals("clone()Ljava/lang/Object;")) break;
//                return CGLIB$clone$4$Proxy;
//            }
//            case 1826985398: {
//                if (!string.equals("equals(Ljava/lang/Object;)Z")) break;
//                return CGLIB$equals$1$Proxy;
//            }
//            case 1913648695: {
//                if (!string.equals("toString()Ljava/lang/String;")) break;
//                return CGLIB$toString$2$Proxy;
//            }
//            case 1984935277: {
//                if (!string.equals("hashCode()I")) break;
//                return CGLIB$hashCode$3$Proxy;
//            }
//        }
//        return null;
//    }
//
//    @Override
//    public final int indexOf(Advisor advisor) {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            return ((Advised)dispatcher.loadObject()).indexOf(advisor);
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final int indexOf(Advice advice) {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            return ((Advised)dispatcher.loadObject()).indexOf(advice);
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final boolean isFrozen() {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            return ((Advised)dispatcher.loadObject()).isFrozen();
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final TargetSource getTargetSource() {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            return ((Advised)dispatcher.loadObject()).getTargetSource();
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    public final boolean isInterfaceProxied(Class clazz) {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            return ((Advised)dispatcher.loadObject()).isInterfaceProxied(clazz);
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final int getAdvisorCount() {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            return ((Advised)dispatcher.loadObject()).getAdvisorCount();
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final Advisor[] getAdvisors() {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            return ((Advised)dispatcher.loadObject()).getAdvisors();
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    public final Class[] getProxiedInterfaces() {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            return ((Advised)dispatcher.loadObject()).getProxiedInterfaces();
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final void addAdvice(Advice advice) throws AopConfigException {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            ((Advised)dispatcher.loadObject()).addAdvice(advice);
//            return;
//        }
//        catch (Error | RuntimeException | AopConfigException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final void addAdvice(int n, Advice advice) throws AopConfigException {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            ((Advised)dispatcher.loadObject()).addAdvice(n, advice);
//            return;
//        }
//        catch (Error | RuntimeException | AopConfigException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final void addAdvisor(Advisor advisor) throws AopConfigException {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            ((Advised)dispatcher.loadObject()).addAdvisor(advisor);
//            return;
//        }
//        catch (Error | RuntimeException | AopConfigException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final void addAdvisor(int n, Advisor advisor) throws AopConfigException {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            ((Advised)dispatcher.loadObject()).addAdvisor(n, advisor);
//            return;
//        }
//        catch (Error | RuntimeException | AopConfigException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final void setPreFiltered(boolean bl) {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            ((Advised)dispatcher.loadObject()).setPreFiltered(bl);
//            return;
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final boolean removeAdvice(Advice advice) {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            return ((Advised)dispatcher.loadObject()).removeAdvice(advice);
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final boolean isProxyTargetClass() {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            return ((Advised)dispatcher.loadObject()).isProxyTargetClass();
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final void setExposeProxy(boolean bl) {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            ((Advised)dispatcher.loadObject()).setExposeProxy(bl);
//            return;
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final void removeAdvisor(int n) throws AopConfigException {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            ((Advised)dispatcher.loadObject()).removeAdvisor(n);
//            return;
//        }
//        catch (Error | RuntimeException | AopConfigException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final boolean removeAdvisor(Advisor advisor) {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            return ((Advised)dispatcher.loadObject()).removeAdvisor(advisor);
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final void setTargetSource(TargetSource targetSource) {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            ((Advised)dispatcher.loadObject()).setTargetSource(targetSource);
//            return;
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final boolean replaceAdvisor(Advisor advisor, Advisor advisor2) throws AopConfigException {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            return ((Advised)dispatcher.loadObject()).replaceAdvisor(advisor, advisor2);
//        }
//        catch (Error | RuntimeException | AopConfigException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final boolean isExposeProxy() {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            return ((Advised)dispatcher.loadObject()).isExposeProxy();
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final boolean isPreFiltered() {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            return ((Advised)dispatcher.loadObject()).isPreFiltered();
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public final String toProxyConfigString() {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            return ((Advised)dispatcher.loadObject()).toProxyConfigString();
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    public final Class getTargetClass() {
//        try {
//            Dispatcher dispatcher = this.CGLIB$CALLBACK_4;
//            if (dispatcher == null) {
//                UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//                dispatcher = this.CGLIB$CALLBACK_4;
//            }
//            return ((TargetClassAware)dispatcher.loadObject()).getTargetClass();
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    public UserService$$SpringCGLIB$$0() {
//        UserService$$SpringCGLIB$$0 userService$$SpringCGLIB$$0 = this;
//        try {
//            UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(userService$$SpringCGLIB$$0);
//            return;
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    public static void CGLIB$SET_THREAD_CALLBACKS(Callback[] callbackArray) {
//        CGLIB$THREAD_CALLBACKS.set(callbackArray);
//    }
//
//    public static void CGLIB$SET_STATIC_CALLBACKS(Callback[] callbackArray) {
//        CGLIB$STATIC_CALLBACKS = callbackArray;
//    }
//
//    private static final void CGLIB$BIND_CALLBACKS(Object object) {
//        block2: {
//            Object object2;
//            UserService$$SpringCGLIB$$0 userService$$SpringCGLIB$$0;
//            block3: {
//                userService$$SpringCGLIB$$0 = (UserService$$SpringCGLIB$$0)object;
//                if (userService$$SpringCGLIB$$0.CGLIB$BOUND) break block2;
//                userService$$SpringCGLIB$$0.CGLIB$BOUND = true;
//                object2 = CGLIB$THREAD_CALLBACKS.get();
//                if (object2 != null) break block3;
//                object2 = CGLIB$STATIC_CALLBACKS;
//                if (CGLIB$STATIC_CALLBACKS == null) break block2;
//            }
//            Callback[] callbackArray = (Callback[])object2;
//            UserService$$SpringCGLIB$$0 userService$$SpringCGLIB$$02 = userService$$SpringCGLIB$$0;
//            userService$$SpringCGLIB$$02.CGLIB$CALLBACK_6 = (MethodInterceptor)callbackArray[6];
//            userService$$SpringCGLIB$$02.CGLIB$CALLBACK_5 = (MethodInterceptor)callbackArray[5];
//            userService$$SpringCGLIB$$02.CGLIB$CALLBACK_4 = (Dispatcher)callbackArray[4];
//            userService$$SpringCGLIB$$02.CGLIB$CALLBACK_3 = (Dispatcher)callbackArray[3];
//            userService$$SpringCGLIB$$02.CGLIB$CALLBACK_2 = (NoOp)callbackArray[2];
//            userService$$SpringCGLIB$$02.CGLIB$CALLBACK_1 = (MethodInterceptor)callbackArray[1];
//            userService$$SpringCGLIB$$02.CGLIB$CALLBACK_0 = (MethodInterceptor)callbackArray[0];
//        }
//    }
//
//    @Override
//    public Object newInstance(Callback[] callbackArray) {
//        try {
//            UserService$$SpringCGLIB$$0.CGLIB$SET_THREAD_CALLBACKS(callbackArray);
//            UserService$$SpringCGLIB$$0 userService$$SpringCGLIB$$0 = new UserService$$SpringCGLIB$$0();
//            UserService$$SpringCGLIB$$0.CGLIB$SET_THREAD_CALLBACKS(null);
//            return userService$$SpringCGLIB$$0;
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public Object newInstance(Callback callback) {
//        try {
//            throw new IllegalStateException("More than one callback object required");
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public Object newInstance(Class[] classArray, Object[] objectArray, Callback[] callbackArray) {
//        try {
//            UserService$$SpringCGLIB$$0 userService$$SpringCGLIB$$0;
//            UserService$$SpringCGLIB$$0.CGLIB$SET_THREAD_CALLBACKS(callbackArray);
//            Class[] classArray2 = classArray;
//            switch (classArray.length) {
//                case 0: {
//                    userService$$SpringCGLIB$$0 = new UserService$$SpringCGLIB$$0();
//                    break;
//                }
//                default: {
//                    throw new IllegalArgumentException("Constructor not found");
//                }
//            }
//            UserService$$SpringCGLIB$$0.CGLIB$SET_THREAD_CALLBACKS(null);
//            return userService$$SpringCGLIB$$0;
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public Callback getCallback(int n) {
//        try {
//            Callback callback;
//            UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//            UserService$$SpringCGLIB$$0 userService$$SpringCGLIB$$0 = this;
//            switch (n) {
//                case 0: {
//                    callback = userService$$SpringCGLIB$$0.CGLIB$CALLBACK_0;
//                    break;
//                }
//                case 1: {
//                    callback = userService$$SpringCGLIB$$0.CGLIB$CALLBACK_1;
//                    break;
//                }
//                case 2: {
//                    callback = userService$$SpringCGLIB$$0.CGLIB$CALLBACK_2;
//                    break;
//                }
//                case 3: {
//                    callback = userService$$SpringCGLIB$$0.CGLIB$CALLBACK_3;
//                    break;
//                }
//                case 4: {
//                    callback = userService$$SpringCGLIB$$0.CGLIB$CALLBACK_4;
//                    break;
//                }
//                case 5: {
//                    callback = userService$$SpringCGLIB$$0.CGLIB$CALLBACK_5;
//                    break;
//                }
//                case 6: {
//                    callback = userService$$SpringCGLIB$$0.CGLIB$CALLBACK_6;
//                    break;
//                }
//                default: {
//                    callback = null;
//                }
//            }
//            return callback;
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public void setCallback(int n, Callback callback) {
//        try {
//            switch (n) {
//                case 0: {
//                    this.CGLIB$CALLBACK_0 = (MethodInterceptor)callback;
//                    break;
//                }
//                case 1: {
//                    this.CGLIB$CALLBACK_1 = (MethodInterceptor)callback;
//                    break;
//                }
//                case 2: {
//                    this.CGLIB$CALLBACK_2 = (NoOp)callback;
//                    break;
//                }
//                case 3: {
//                    this.CGLIB$CALLBACK_3 = (Dispatcher)callback;
//                    break;
//                }
//                case 4: {
//                    this.CGLIB$CALLBACK_4 = (Dispatcher)callback;
//                    break;
//                }
//                case 5: {
//                    this.CGLIB$CALLBACK_5 = (MethodInterceptor)callback;
//                    break;
//                }
//                case 6: {
//                    this.CGLIB$CALLBACK_6 = (MethodInterceptor)callback;
//                    break;
//                }
//            }
//            return;
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public Callback[] getCallbacks() {
//        try {
//            UserService$$SpringCGLIB$$0.CGLIB$BIND_CALLBACKS(this);
//            UserService$$SpringCGLIB$$0 userService$$SpringCGLIB$$0 = this;
//            return new Callback[]{this.CGLIB$CALLBACK_0, this.CGLIB$CALLBACK_1, this.CGLIB$CALLBACK_2, this.CGLIB$CALLBACK_3, this.CGLIB$CALLBACK_4, this.CGLIB$CALLBACK_5, this.CGLIB$CALLBACK_6};
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    @Override
//    public void setCallbacks(Callback[] callbackArray) {
//        try {
//            this.CGLIB$CALLBACK_0 = (MethodInterceptor)callbackArray[0];
//            this.CGLIB$CALLBACK_1 = (MethodInterceptor)callbackArray[1];
//            this.CGLIB$CALLBACK_2 = (NoOp)callbackArray[2];
//            this.CGLIB$CALLBACK_3 = (Dispatcher)callbackArray[3];
//            this.CGLIB$CALLBACK_4 = (Dispatcher)callbackArray[4];
//            this.CGLIB$CALLBACK_5 = (MethodInterceptor)callbackArray[5];
//            Callback[] callbackArray2 = callbackArray;
//            UserService$$SpringCGLIB$$0 userService$$SpringCGLIB$$0 = this;
//            this.CGLIB$CALLBACK_6 = (MethodInterceptor)callbackArray[6];
//            return;
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//
//    static {
//        UserService$$SpringCGLIB$$0.CGLIB$STATICHOOK8();
//        UserService$$SpringCGLIB$$0.CGLIB$STATICHOOK7();
//    }
//
//    static void CGLIB$STATICHOOK8() {
//        try {
//            return;
//        }
//        catch (Error | RuntimeException throwable) {
//            throw throwable;
//        }
//        catch (Throwable throwable) {
//            throw new UndeclaredThrowableException(throwable);
//        }
//    }
//}