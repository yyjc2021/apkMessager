package com.google.common.base;

import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C0RU;

/* loaded from: classes4.dex */
public abstract class Throwables {
    public static final Method getStackTraceDepthMethod;
    public static final Method getStackTraceElementMethod;
    public static final Object jla;

    static {
        Method method;
        Object objInvoke = null;
        try {
            try {
                objInvoke = Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", null).invoke(null, null);
            } catch (ThreadDeath e) {
                throw e;
            }
        } catch (Throwable unused) {
        }
        jla = objInvoke;
        Method method2 = null;
        if (objInvoke == null) {
            method = null;
        } else {
            method = null;
            try {
                method = Class.forName("sun.misc.JavaLangAccess", false, null).getMethod("getStackTraceElement", Throwable.class, Integer.TYPE);
            } catch (Throwable unused2) {
            }
        }
        getStackTraceElementMethod = method;
        if (objInvoke != null) {
            try {
                Method method3 = null;
                try {
                    method3 = Class.forName("sun.misc.JavaLangAccess", false, null).getMethod("getStackTraceDepth", Throwable.class);
                } catch (ThreadDeath e2) {
                    throw e2;
                } catch (Throwable unused3) {
                }
                if (method3 != null) {
                    method3.invoke(objInvoke, new Throwable());
                    method2 = method3;
                }
            } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused4) {
            }
        }
        getStackTraceDepthMethod = method2;
    }

    public static List getCausalChain(Throwable throwable) {
        if (throwable == null) {
            Preconditions.checkNotNull(throwable);
            throw C0RU.createAndThrow();
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(throwable);
        boolean z = false;
        Throwable cause = throwable;
        while (true) {
            throwable = throwable.getCause();
            if (throwable == null) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add(throwable);
            if (throwable == cause) {
                throw new IllegalArgumentException("Loop in causal chain detected.", throwable);
            }
            if (z) {
                cause = cause.getCause();
            }
            z = !z;
        }
    }

    public static Throwable getRootCause(Throwable throwable) {
        boolean z = false;
        Throwable cause = throwable;
        while (true) {
            Throwable cause2 = throwable.getCause();
            if (cause2 == null) {
                return throwable;
            }
            if (cause2 == cause) {
                throw new IllegalArgumentException("Loop in causal chain detected.", cause2);
            }
            if (z) {
                cause = cause.getCause();
            }
            z = !z;
            throwable = cause2;
        }
    }

    @Deprecated
    public static RuntimeException propagate(Throwable throwable) {
        throwIfUnchecked(throwable);
        throw AnonymousClass001.A0U(throwable);
    }

    @Deprecated
    public static void propagateIfPossible(Throwable throwable, Class declaredType) {
        throwIfInstanceOf(throwable, declaredType);
        throwIfUnchecked(throwable);
    }

    @NeverInline
    public static void throwIfInstanceOf(Throwable throwable, Class declaredType) {
        Preconditions.checkNotNull(throwable);
        if (declaredType.isInstance(throwable)) {
            throw ((Throwable) declaredType.cast(throwable));
        }
    }

    @NeverInline
    public static void throwIfUnchecked(Throwable throwable) throws Throwable {
        Preconditions.checkNotNull(throwable);
        if ((throwable instanceof RuntimeException) || (throwable instanceof Error)) {
            throw throwable;
        }
    }
}
