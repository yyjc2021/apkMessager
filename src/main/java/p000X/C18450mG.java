package p000X;

import android.util.Log;
import com.facebook.common.dextricks.classid.ClassId;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.0mG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C18450mG extends ClassLoader {
    public static volatile C18450mG A07;
    public AtomicReference A00;
    public boolean A01;
    public Field A02;
    public Method A03;
    public ClassLoader A04;
    public ClassLoader A05;
    public ThreadLocal A06;

    @Deprecated
    public synchronized void A04(InterfaceC16460iL interfaceC16460iL) {
        A05(interfaceC16460iL, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023 A[Catch: all -> 0x0056, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:7:0x000d, B:9:0x0013, B:10:0x0017, B:11:0x001b, B:12:0x0023, B:14:0x0051), top: B:20:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:7:0x000d, B:9:0x0013, B:10:0x0017, B:11:0x001b, B:12:0x0023, B:14:0x0051), top: B:20:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A05(InterfaceC16460iL interfaceC16460iL, List list) {
        AtomicReference atomicReference;
        if (list != null) {
            if (list.isEmpty()) {
                atomicReference = this.A00;
                ArrayList arrayListA0u = AnonymousClass001.A0u(((ArrayList) atomicReference.get()).size() + 1);
                arrayListA0u.addAll((Collection) atomicReference.get());
                arrayListA0u.add(interfaceC16460iL);
                atomicReference.set(arrayListA0u);
                if (((ArrayList) atomicReference.get()).size() == 1) {
                }
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    try {
                        Class.forName(strA0h);
                    } catch (ClassNotFoundException unused) {
                        AbstractC10760Rg.A1F("Cannot register fallback because of failure to preload class: ", strA0h, "PluginClassLoader");
                    }
                }
                atomicReference = this.A00;
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(((ArrayList) atomicReference.get()).size() + 1);
                arrayListA0u2.addAll((Collection) atomicReference.get());
                arrayListA0u2.add(interfaceC16460iL);
                atomicReference.set(arrayListA0u2);
                if (((ArrayList) atomicReference.get()).size() == 1) {
                    A03();
                }
            }
        }
    }

    public static synchronized C18450mG A00() {
        C18450mG c18450mG;
        if (A07 == null) {
            try {
                ClassLoader classLoader = C18450mG.class.getClassLoader();
                if (C09280Jv.class.getClassLoader() instanceof DelegateLastClassLoader) {
                    C18460mH c18460mH = new C18460mH(classLoader);
                    Field field = (Field) AbstractC16800j2.A00(BaseDexClassLoader.class, "sharedLibraryLoaders", "[Ljava/lang/ClassLoader;", 2);
                    c18460mH.A01 = field;
                    if (field == null) {
                        throw AnonymousClass001.A0T("Could not get sharedLibraryLoaders field.");
                    }
                    field.setAccessible(true);
                    Field field2 = (Field) AbstractC16800j2.A00(BaseDexClassLoader.class, "pathList", "Ldalvik/system/DexPathList;", 2);
                    if (field2 == null) {
                        throw AnonymousClass001.A0T("Could not get DexPathList field.");
                    }
                    field2.setAccessible(true);
                    Object obj = field2.get(classLoader);
                    c18460mH.A00 = obj;
                    if (obj == null) {
                        throw AnonymousClass001.A0T("DexPath list is null.");
                    }
                    Method method = (Method) AbstractC16800j2.A00(obj.getClass(), "findClass", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/Class;", 0);
                    c18460mH.A02 = method;
                    if (method == null) {
                        throw AnonymousClass001.A0T("Could not get find class method in DexPathList.");
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c18450mG = c18460mH;
                } else {
                    c18450mG = new C18450mG(classLoader);
                }
                A07 = c18450mG;
            } catch (Exception e) {
                Log.w("PluginClassLoader", "PluginClassLoader.get: failed to create instance", e);
            }
        }
        return A07;
    }

    public Boolean A01() throws ClassNotFoundException {
        try {
            Class.forName(ClassId.class.getName());
            return AnonymousClass001.A0K();
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public void A02() throws IllegalAccessException, IllegalArgumentException {
        ClassLoader classLoader = this.A04;
        if (!classLoader.toString().startsWith("dalvik.system.PathClassLoader") || !(classLoader.getParent() instanceof C18450mG)) {
            Log.w("PluginClassLoader", "Non-standard class loader chain. PluginClassLoader will not be uninstalled");
            return;
        }
        try {
            this.A02.set(classLoader, this.A05);
            this.A01 = false;
            Log.w("PluginClassLoader", "Uninstalled PluginClassLoader");
        } catch (IllegalAccessException unused) {
            Log.w("PluginClassLoader", "Failed to uninstall PluginClassLoader");
        }
    }

    @Override // java.lang.ClassLoader
    public Class findClass(String str) {
        Class cls;
        ThreadLocal threadLocal = this.A06;
        Object obj = threadLocal.get();
        threadLocal.set(Boolean.TRUE);
        try {
            ArrayList arrayList = (ArrayList) this.A00.get();
            if (obj == null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC16460iL) it.next()).AF5(str);
                }
            }
            try {
                cls = (Class) this.A03.invoke(this.A04, str);
            } catch (IllegalAccessException | InvocationTargetException unused) {
                cls = null;
            }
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
            throw new ClassNotFoundException(str);
        } finally {
            if (obj == null) {
                threadLocal.remove();
            }
        }
    }

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("PluginClassLoader[");
        sbA0o.append(this.A04);
        sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sbA0o.append(this.A05);
        return AnonymousClass001.A0e("]", sbA0o);
    }

    public C18450mG(ClassLoader classLoader) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        super(classLoader.getParent());
        this.A04 = classLoader;
        this.A05 = classLoader.getParent();
        Method declaredMethod = ClassLoader.class.getDeclaredMethod("findClass", String.class);
        this.A03 = declaredMethod;
        declaredMethod.setAccessible(true);
        Field declaredField = ClassLoader.class.getDeclaredField("parent");
        this.A02 = declaredField;
        declaredField.setAccessible(true);
        this.A00 = new AtomicReference(AnonymousClass001.A0t());
        this.A06 = new ThreadLocal();
    }

    public void A03() throws IllegalAccessException, IllegalArgumentException {
        String str;
        if (A01().booleanValue()) {
            ClassLoader classLoader = this.A04;
            String string = classLoader.toString();
            if (classLoader.getParent().toString().startsWith("java.lang.BootClassLoader") && string.startsWith("dalvik.system.PathClassLoader")) {
                try {
                    this.A02.set(classLoader, this);
                    this.A01 = true;
                    Log.w("PluginClassLoader", "Installed PluginClassLoader");
                    return;
                } catch (IllegalAccessException unused) {
                    Log.w("PluginClassLoader", "Failed to install PluginClassLoader");
                    return;
                }
            }
            str = "Non-standard class loader chain. PluginClassLoader not installed";
        } else {
            str = "PluginClassLoader: forceClassPreload() failed";
        }
        Log.w("PluginClassLoader", str);
    }
}
