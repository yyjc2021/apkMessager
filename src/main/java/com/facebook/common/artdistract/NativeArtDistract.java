package com.facebook.common.artdistract;

import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import p000X.C09990Nr;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public final class NativeArtDistract {

    /* renamed from: ML */
    public static final C09990Nr f3509ML = C09990Nr.A00("NativeArtDistract");
    public static final boolean PLATFORM_SUPPORTED;

    static {
        boolean z = false;
        try {
            C20050pB.loadLibrary("artdistract");
            z = true;
        } catch (UnsatisfiedLinkError e) {
            f3509ML.A05("Can't load ArtDistract lib", e);
        }
        PLATFORM_SUPPORTED = z;
    }

    public static final void findAccessFlagMethod1() {
        throw new UnsupportedOperationException();
    }

    private final int findAccessFlagMethod2() {
        throw new UnsupportedOperationException();
    }

    public static Method getProxyMethodForOffset() throws IllegalArgumentException {
        Class<?> proxyClass = Proxy.getProxyClass(IArtDistractOffsetHelper.class.getClassLoader(), IArtDistractOffsetHelper.class);
        new Object[1][0] = proxyClass;
        try {
            return proxyClass.getDeclaredMethod("test", null);
        } catch (NoSuchMethodException e) {
            f3509ML.A0C(e, "We were unable to get a proxy method for offset", new Object[0]);
            return null;
        }
    }

    public static boolean hookMethod(Method method, Object obj, Method method2, boolean z) {
        if (isSupported()) {
            return nativeHookMethod(method, obj, method2, false);
        }
        return false;
    }

    public static boolean isSupported() {
        return PLATFORM_SUPPORTED;
    }

    public static native boolean nativeAllowCrossPackageAccess();

    public static native boolean nativeHookMethod(Method method, Object obj, Method method2, boolean z);

    public static native boolean nativeInit();

    private int stubTestMethod() {
        throw new UnsupportedOperationException();
    }
}
