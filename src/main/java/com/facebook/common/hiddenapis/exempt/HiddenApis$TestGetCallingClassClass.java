package com.facebook.common.hiddenapis.exempt;

import android.os.Build;
import dalvik.system.VMStack;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p000X.C09990Nr;
import p000X.C17140ji;
import sun.reflect.Reflection;

/* loaded from: classes.dex */
public class HiddenApis$TestGetCallingClassClass {
    public static boolean testSunReflectGetCallingClass() throws ClassNotFoundException {
        if (33 <= Build.VERSION.SDK_INT) {
            return false;
        }
        C09990Nr unused = C17140ji.A0D;
        try {
            Class callerClass = Reflection.getCallerClass();
            if (HiddenApis$TestGetCallingClassClass.class.equals(callerClass)) {
                C09990Nr unused2 = C17140ji.A0D;
                return true;
            }
            C17140ji.A0D.A08("Cannot call sun.reflect.Reflection.getCallerClass on this platform. Got result: %s but expected: %s", callerClass, HiddenApis$TestGetCallingClassClass.class);
            return false;
        } catch (NoClassDefFoundError | NoSuchMethodError e) {
            C17140ji.A0D.A06("Cannot call sun.reflect.Reflection.getCallerClass on this platform", e);
            return false;
        }
    }

    public static boolean callAndCheckVMStackGetStackClass2(Method method) throws ClassNotFoundException {
        C09990Nr unused = C17140ji.A0D;
        Object[] objArr = {method.getDeclaringClass(), method.getName()};
        try {
            Class cls = (Class) method.invoke(null, null);
            if (!HiddenApis$TestGetCallingClassClass.class.equals(cls)) {
                C17140ji.A0D.A08("Cannot call %s.%s on this platform. Got result: %s but expected: %s", method.getDeclaringClass(), method.getName(), cls, HiddenApis$TestGetCallingClassClass.class);
                return false;
            }
            C09990Nr unused2 = C17140ji.A0D;
            Object[] objArr2 = {method.getDeclaringClass(), method.getName()};
            return true;
        } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            C17140ji.A0D.A0D(e, "Cannot call %s.%s on this platform", method.getDeclaringClass(), method.getName());
            return false;
        }
    }

    public static boolean testJdkInternalReflectGetCallingClass() throws ClassNotFoundException {
        C09990Nr unused = C17140ji.A0D;
        try {
            Class callerClass = jdk.internal.reflect.Reflection.getCallerClass();
            if (HiddenApis$TestGetCallingClassClass.class.equals(callerClass)) {
                C09990Nr unused2 = C17140ji.A0D;
                return true;
            }
            C17140ji.A0D.A08("Cannot call jdk.internal.reflect.Reflection.getCallerClass on this platform. Got result: %s but expected: %s", callerClass, HiddenApis$TestGetCallingClassClass.class);
            return false;
        } catch (Throwable th) {
            C17140ji.A0D.A06("Cannot call jdk.internal.reflect.Reflection.getCallerClass on this platform", th);
            return false;
        }
    }

    public static boolean testVMStackGetCallingClassLoader() throws ClassNotFoundException {
        C09990Nr unused = C17140ji.A0D;
        try {
            ClassLoader callingClassLoader = VMStack.getCallingClassLoader();
            ClassLoader classLoader = HiddenApis$TestGetCallingClassClass.class.getClassLoader();
            if (classLoader == null || !classLoader.equals(callingClassLoader)) {
                C17140ji.A0D.A08("Cannot call VMStack.getCallingClassLoader on this platform. Got result: %s but expected: %s", callingClassLoader, classLoader);
                return false;
            }
            C09990Nr unused2 = C17140ji.A0D;
            return false;
        } catch (NoClassDefFoundError | NoSuchMethodError e) {
            C17140ji.A0D.A06("Cannot call VMStack.getCallingClassLoader on this platform", e);
            return false;
        }
    }
}
