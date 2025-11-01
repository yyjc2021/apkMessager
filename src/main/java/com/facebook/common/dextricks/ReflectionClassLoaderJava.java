package com.facebook.common.dextricks;

import com.facebook.common.appcomponentfactory.doppelganger.DoppelDexStatus;
import dalvik.system.PathClassLoader;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16560id;

/* loaded from: classes.dex */
public final class ReflectionClassLoaderJava extends ReflectionClassLoader {
    public static final String TAG = "ReflectionClassLoaderJava";

    private boolean maybeLoadFromParent() {
        if (!DoppelDexStatus.A01.booleanValue()) {
            return false;
        }
        ClassLoader parent = getParent();
        if (parent != null && parent.getClass() == PathClassLoader.class) {
            return true;
        }
        AbstractC16560id.A03(TAG, "Doppel-dex is enabled, but parent is not PathClassLoader, something is wrong.", new Object[0]);
        return false;
    }

    @Override // java.lang.ClassLoader
    public Class loadClass(String str, boolean z) throws ClassNotFoundException {
        ClassLoader parent;
        try {
            if (ReflectionClassLoader.maybeFallbackLoadDexes(str)) {
                return this.mPutativeLoader.loadClass(str);
            }
            if (!maybeLoadFromParent() || (parent = getParent()) == null) {
                throw new ClassNotFoundException(str);
            }
            return parent.loadClass(str);
        } catch (Exception e) {
            throw new ClassNotFoundException(AbstractC10760Rg.A0Z("ReflectionClassLoaderJava fallback load failed for ", str), e);
        }
    }
}
