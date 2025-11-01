package com.facebook.common.classmarkers;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36437HSs;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;

/* loaded from: classes9.dex */
public final class DynamicClassMarkerCreation {
    public static final ConcurrentHashMap CLASS_NAME_TO_NUM = new ConcurrentHashMap();
    public static final Class[] DYANMIC_CLASS_INTERFACES = {ClassLoadMarker.class};
    public static final Class[][] EMPTY_EXCEPTIONS_ARRAY = new Class[0][];
    public static final Object[] EMPTY_METHOD_ARRAY;
    public static final String END_MARKER = "LoadMarkerEnd";
    public static final boolean IS_SUPPORTED;
    public static final int MAX_CLASS_NUM = 5;
    public static final int NO_NUM = -1;
    public static Method Proxy_generateProxyNew = null;
    public static Method Proxy_generateProxyOld = null;
    public static final String START_MARKER = "LoadMarkerStart";
    public static final Class TAG = DynamicClassMarkerCreation.class;

    public interface ClassLoadMarker {
    }

    static {
        Object[] objArr;
        boolean z;
        boolean z2 = true;
        try {
            objArr = (Object[]) Array.newInstance(Class.forName("java.lang.reflect.ArtMethod"), 0);
        } catch (ClassNotFoundException unused) {
            objArr = new Method[0];
        }
        EMPTY_METHOD_ARRAY = objArr;
        try {
            Method declaredMethod = Proxy.class.getDeclaredMethod("generateProxy", String.class, Class[].class, ClassLoader.class, objArr.getClass(), Class[][].class);
            Proxy_generateProxyNew = declaredMethod;
            declaredMethod.setAccessible(true);
            z = true;
        } catch (NoSuchMethodException unused2) {
            Proxy_generateProxyNew = null;
            z = false;
        }
        if (Proxy_generateProxyNew == null) {
            try {
                Method declaredMethod2 = Proxy.class.getDeclaredMethod("generateProxy", String.class, Class[].class, ClassLoader.class);
                Proxy_generateProxyOld = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
                Proxy_generateProxyOld = null;
            }
        } else {
            z2 = z;
        }
        IS_SUPPORTED = z2;
    }

    public static void commonGenerateClassLoadMarker(String str, String str2, String str3) {
        String strA0Z = AbstractC10760Rg.A0Z(str, str2);
        int nextNumForClass = getNextNumForClass(strA0Z);
        if (nextNumForClass != -1) {
            generateClassLoadMarker(getClassName(strA0Z, str3, nextNumForClass));
        }
    }

    public static void generateClassLoadMarker(String str) {
        generateProxy(str, DYANMIC_CLASS_INTERFACES, DynamicClassMarkerCreation.class.getClassLoader(), EMPTY_METHOD_ARRAY, EMPTY_EXCEPTIONS_ARRAY);
    }

    public static void generateClassLoadMarkerEnd(String str) {
        generateClassLoadMarkerEnd(str, null);
    }

    public static void generateClassLoadMarkerStart(String str) {
        if (IS_SUPPORTED) {
            commonGenerateClassLoadMarker(str, START_MARKER, null);
        }
    }

    public static Class generateProxy(String str, Class[] clsArr, ClassLoader classLoader, Object[] objArr, Class[][] clsArr2) {
        Method method;
        try {
            method = Proxy_generateProxyNew;
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
        if (method != null) {
            return (Class) method.invoke(null, str, clsArr, classLoader, objArr, clsArr2);
        }
        Method method2 = Proxy_generateProxyOld;
        if (method2 != null) {
            return (Class) method2.invoke(null, str, clsArr, classLoader);
        }
        return null;
    }

    public static String getClassName(String str, String str2, int i) {
        StringBuilder sbA0o = AnonymousClass001.A0o(str);
        if (str2 != null) {
            sbA0o.append('-');
            sbA0o.append(str2);
            sbA0o.append('-');
        }
        return AbstractC93734aB.A1A(sbA0o, i);
    }

    public static String getClassNameWithoutNum(String str, String str2) {
        return AbstractC10760Rg.A0Z(str, str2);
    }

    public static int getCurrentNumForClass(String str) {
        AtomicInteger atomicInteger = (AtomicInteger) CLASS_NAME_TO_NUM.get(str);
        if (atomicInteger != null) {
            return atomicInteger.get();
        }
        return -1;
    }

    public static int getNextNumForClass(String str) {
        int iIncrementAndGet;
        ConcurrentHashMap concurrentHashMap = CLASS_NAME_TO_NUM;
        AtomicInteger atomicIntegerA16 = (AtomicInteger) concurrentHashMap.get(str);
        if (atomicIntegerA16 == null) {
            atomicIntegerA16 = AbstractC36437HSs.A16();
            AtomicInteger atomicInteger = (AtomicInteger) concurrentHashMap.putIfAbsent(str, atomicIntegerA16);
            if (atomicInteger != null) {
                atomicIntegerA16 = atomicInteger;
            }
        }
        if (5 < atomicIntegerA16.get() || (iIncrementAndGet = atomicIntegerA16.incrementAndGet()) > 5) {
            return -1;
        }
        return iIncrementAndGet;
    }

    public static void generateClassLoadMarkerEnd(String str, String str2) {
        int currentNumForClass;
        if (IS_SUPPORTED && (currentNumForClass = getCurrentNumForClass(AbstractC10760Rg.A0Z(str, START_MARKER))) != -1) {
            int currentNumForClass2 = getCurrentNumForClass(AbstractC10760Rg.A0Z(str, END_MARKER));
            if (currentNumForClass2 != -1 && currentNumForClass - 1 != currentNumForClass2) {
                return;
            }
            commonGenerateClassLoadMarker(str, END_MARKER, str2);
        }
    }
}
