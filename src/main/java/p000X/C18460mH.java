package p000X;

import android.util.Log;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0mH */
/* loaded from: classes.dex */
public final class C18460mH extends C18450mG {
    public Object A00;
    public Field A01;
    public Method A02;
    public static final Object A04 = AnonymousClass001.A0S();
    public static final ClassNotFoundException A03 = new ClassNotFoundException("PluginClassLoaderEmbedded");

    @Override // p000X.C18450mG
    public void A02() {
        int length;
        String str;
        String str2;
        Field field = this.A01;
        if (field == null) {
            str = "PCLEmbedded";
            str2 = "mSharedLibraryLoadersField is null";
        } else {
            if (super.A01) {
                try {
                    synchronized (A04) {
                        ClassLoader classLoader = this.A04;
                        ClassLoader[] classLoaderArr = (ClassLoader[]) field.get(classLoader);
                        if (classLoaderArr == null || (length = classLoaderArr.length) == 0) {
                            Log.w("PCLEmbedded", "Nothing to uninstall from null shared library loaders");
                        } else if (classLoaderArr[0] != this) {
                            Log.w("PCLEmbedded", "PluginClassLoader is not the first in the shared library loaders");
                        } else {
                            int i = length - 1;
                            ClassLoader[] classLoaderArr2 = new ClassLoader[i];
                            if (i > 0) {
                                System.arraycopy(classLoaderArr, 1, classLoaderArr2, 0, i);
                            }
                            field.set(classLoader, classLoaderArr2.clone());
                            Log.w("PCLEmbedded", "Successfully uninstalled PluginClassLoader from shared library loaders");
                            super.A01 = false;
                        }
                    }
                    return;
                } catch (IllegalAccessException e) {
                    Log.w("PCLEmbedded", "Failed to install PluginClassLoader in shared library loaders", e);
                    return;
                }
            }
            str = "PCLEmbedded";
            str2 = "Not installed.";
        }
        Log.w(str, str2);
    }

    @Override // p000X.C18450mG
    public void A03() {
        String str;
        String str2;
        Field field = this.A01;
        if (field == null) {
            str = "PCLEmbedded";
            str2 = "mSharedLibraryLoadersField is null";
        } else if (super.A01) {
            str = "PCLEmbedded";
            str2 = "Already installed";
        } else {
            if (A01().booleanValue()) {
                try {
                    synchronized (A04) {
                        ClassLoader classLoader = this.A04;
                        ClassLoader[] classLoaderArr = (ClassLoader[]) field.get(classLoader);
                        ClassLoader[] classLoaderArr2 = new ClassLoader[1];
                        if (classLoaderArr != null) {
                            int length = classLoaderArr.length;
                            classLoaderArr2 = new ClassLoader[length + 1];
                            System.arraycopy(classLoaderArr, 0, classLoaderArr2, 1, length);
                        }
                        classLoaderArr2[0] = this;
                        field.set(classLoader, classLoaderArr2.clone());
                        super.A01 = true;
                        Log.w("PCLEmbedded", "Successfully installed PluginClassLoader in shared library loaders");
                    }
                    return;
                } catch (IllegalAccessException e) {
                    Log.w("PCLEmbedded", "Failed to install PluginClassLoader in shared library loaders", e);
                    return;
                }
            }
            str = "PCLEmbedded";
            str2 = "Installation failed, because that forceClassPreload failed";
        }
        Log.w(str, str2);
    }

    @Override // p000X.C18450mG, java.lang.ClassLoader
    public Class findClass(String str) {
        ThreadLocal threadLocal = this.A06;
        Object obj = threadLocal.get();
        threadLocal.set(Boolean.TRUE);
        try {
            try {
                ArrayList arrayList = (ArrayList) super.A00.get();
                if (arrayList == null) {
                    throw A03;
                }
                if (obj == null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC16460iL) it.next()).AF5(str);
                    }
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Class cls = (Class) this.A02.invoke(this.A00, str, arrayListA0t);
                if (cls != null) {
                    if (obj == null) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC16460iL) it2.next()).AF3(str, cls);
                        }
                    }
                    return cls;
                }
                if (obj == null) {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        ((InterfaceC16460iL) it3.next()).AF4(str);
                    }
                }
                if (!arrayListA0t.isEmpty()) {
                    Log.e("PCLEmbedded", AbstractC10760Rg.A0Z("Could not load class ", str));
                    Iterator it4 = arrayListA0t.iterator();
                    while (it4.hasNext()) {
                        Log.e("PCLEmbedded", AbstractC10760Rg.A0Z("suppressed:", ((Throwable) it4.next()).getLocalizedMessage()));
                    }
                }
                throw A03;
            } catch (IllegalAccessException | InvocationTargetException e) {
                Log.e("PCLEmbedded", AbstractC10760Rg.A0Z("Could not load class ", str), e);
                throw A03;
            }
        } finally {
            if (obj == null) {
                threadLocal.remove();
            }
        }
    }

    @Override // p000X.C18450mG
    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("PluginClassLoaderEmbeded[");
        sbA0o.append(this.A04);
        sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sbA0o.append(this.A05);
        sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sbA0o.append(this.A01);
        return AnonymousClass001.A0e("]", sbA0o);
    }

    @Override // p000X.C18450mG
    public Boolean A01() throws ClassNotFoundException {
        boolean z = false;
        if (!super.A01().booleanValue()) {
            return false;
        }
        try {
            Class.forName("com.facebook.common.dextricks.DexFileLoadNew");
            z = true;
            return true;
        } catch (ClassNotFoundException e) {
            Log.w("PCLEmbedded", AnonymousClass001.A0Z(e, "Failed to force class preload ", AnonymousClass001.A0k()));
            return z;
        }
    }

    @Override // java.lang.ClassLoader
    public Class loadClass(String str) {
        return findClass(str);
    }
}
