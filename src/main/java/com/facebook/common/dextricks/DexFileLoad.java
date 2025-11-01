package com.facebook.common.dextricks;

import dalvik.system.DexFile;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class DexFileLoad {
    public static boolean sUseLazyLoadDexMethod;

    public class LoadDexMethodHolder {
        public static final Method sLoadDexMethod;

        static {
            Method loadMethodWithClassLoader;
            try {
                loadMethodWithClassLoader = DexFileLoad.getLoadMethodWithClassLoader();
            } catch (SecurityException unused) {
                loadMethodWithClassLoader = null;
            }
            sLoadDexMethod = loadMethodWithClassLoader;
        }

        public static Method safeGetLoadMethodWithClassLoader() {
            try {
                return DexFileLoad.getLoadMethodWithClassLoader();
            } catch (SecurityException unused) {
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022 A[PHI: r3
      0x0022: PHI (r3v4 dalvik.system.DexFile) = (r3v0 dalvik.system.DexFile), (r3v1 dalvik.system.DexFile), (r3v0 dalvik.system.DexFile) binds: [B:3:0x0002, B:15:0x0022, B:8:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DexFile loadDex(String str, String str2, ClassLoader classLoader) {
        Method loadMethodWithClassLoader;
        boolean z;
        DexFile dexFile = null;
        if (classLoader != null) {
            try {
                loadMethodWithClassLoader = sUseLazyLoadDexMethod ? LoadDexMethodHolder.sLoadDexMethod : getLoadMethodWithClassLoader();
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
            if (loadMethodWithClassLoader != null) {
                z = true;
                dexFile = (DexFile) loadMethodWithClassLoader.invoke(null, str, str2, 0, classLoader, null);
            } else {
                z = false;
            }
        }
        return !z ? DexFile.loadDex(str, str2, 0) : dexFile;
    }

    public static Method getLoadMethodWithClassLoader() throws SecurityException {
        for (Method method : DexFile.class.getDeclaredMethods()) {
            if (method.getName().equals("loadDex") && method.getParameterTypes().length >= 5) {
                method.setAccessible(true);
                return method;
            }
        }
        return null;
    }

    public static void init() {
    }

    public static void setUseLazyLoadDexMethod(boolean z) {
        sUseLazyLoadDexMethod = z;
    }
}
