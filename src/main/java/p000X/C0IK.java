package p000X;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.os.StrictMode;
import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* renamed from: X.0IK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0IK {
    public static boolean A00(ApplicationInfo applicationInfo, ClassLoader classLoader, List list, List list2) throws IllegalAccessException, C0Fc, IllegalArgumentException, InvocationTargetException {
        System.currentTimeMillis();
        if (!C0IL.A01) {
            throw new C0Fc("Cannot call needed hidden apis on this platform");
        }
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        StrictMode.VmPolicy.Builder builder = vmPolicy != null ? new StrictMode.VmPolicy.Builder(vmPolicy) : new StrictMode.VmPolicy.Builder();
        try {
            C0IL.A00.invoke(builder, null);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
        }
        StrictMode.setVmPolicy(builder.build());
        try {
            try {
                Field declaredField = Class.forName("dalvik.system.BaseDexClassLoader").getDeclaredField("pathList");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(classLoader);
                Field declaredField2 = Class.forName("dalvik.system.DexPathList").getDeclaredField("dexElements");
                declaredField2.setAccessible(true);
                Object[] objArr = (Object[]) declaredField2.get(obj);
                Field declaredField3 = Class.forName("dalvik.system.DexPathList$Element").getDeclaredField("dexFile");
                declaredField3.setAccessible(true);
                String str = applicationInfo.sourceDir;
                if (str == null) {
                    throw new C0Fc("Cannot find a primary dex name");
                }
                boolean zExists = new File(str).exists();
                boolean z = false;
                for (Object obj2 : objArr) {
                    DexFile dexFile = (DexFile) declaredField3.get(obj2);
                    if (dexFile == null) {
                        z = true;
                    } else {
                        String name = dexFile.getName();
                        if (str.equals(name) || (list.isEmpty() && !zExists && name != null && name.startsWith("/data/app/") && name.endsWith("/base.apk") && name.contains(((PackageItemInfo) applicationInfo).packageName))) {
                            list.add(dexFile);
                        } else {
                            list2.add(dexFile);
                        }
                    }
                }
                return !z;
            } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
                throw new C0Fc("Dalvik system code not of expected form", e);
            }
        } finally {
            if (vmPolicy != null) {
                StrictMode.setVmPolicy(vmPolicy);
            }
            System.currentTimeMillis();
        }
    }
}
