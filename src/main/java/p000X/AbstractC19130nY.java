package p000X;

import android.os.Build;
import android.util.Log;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Stack;

/* renamed from: X.0nY */
/* loaded from: classes.dex */
public abstract class AbstractC19130nY {
    public static C23720vn A00(File file, File file2) throws IOException {
        try {
            return new C23720vn(file2);
        } catch (FileNotFoundException e) {
            try {
                if (file.setWritable(true)) {
                    return new C23720vn(file2);
                }
                throw e;
            } finally {
                if (!file.setWritable(false)) {
                    Log.w("SysUtil", AbstractC10760Rg.A0k("error removing ", file.getCanonicalPath(), " write permission"));
                }
            }
        }
    }

    public static String A01() throws NoSuchMethodException, SecurityException {
        ClassLoader classLoader = C20050pB.class.getClassLoader();
        if (classLoader == null || (classLoader instanceof BaseDexClassLoader)) {
            try {
                return (String) BaseDexClassLoader.class.getMethod("getLdLibraryPath", null).invoke((BaseDexClassLoader) classLoader, null);
            } catch (Exception e) {
                A06(e);
                return null;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ClassLoader ");
        sb.append(classLoader.getClass().getName());
        sb.append(" should be of type BaseDexClassLoader");
        throw new IllegalStateException(sb.toString());
    }

    public static Method A02() throws NoSuchMethodException, SecurityException {
        int i = Build.VERSION.SDK_INT;
        if (i < 23 || i > 27) {
            return null;
        }
        try {
            Method declaredMethod = Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Exception e) {
            A05("SysUtil", "Cannot get nativeLoad method", e);
            return null;
        }
    }

    public static void A03(File file) {
        Stack stack = new Stack();
        stack.push(file);
        ArrayList arrayList = new ArrayList();
        while (!stack.isEmpty()) {
            File file2 = (File) stack.pop();
            if (file2.isDirectory()) {
                arrayList.add(file2);
                File[] fileArrListFiles = file2.listFiles();
                if (fileArrListFiles != null) {
                    for (File file3 : fileArrListFiles) {
                        stack.push(file3);
                    }
                }
            } else {
                A04(file2);
            }
        }
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                A04((File) arrayList.get(size));
            }
        }
    }

    public static void A06(Throwable th) {
        Log.e("SysUtil", "Cannot call getLdLibraryPath", th);
    }

    public static void A04(File file) throws IOException {
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.canWrite() && !parentFile.setWritable(true)) {
            Log.e("SysUtil", AnonymousClass001.A0Z(parentFile, "Enable write permission failed: ", AnonymousClass001.A0k()));
        }
        if (!file.delete() && file.exists()) {
            throw AnonymousClass001.A0H(AnonymousClass001.A0Z(file, "Could not delete file ", AnonymousClass001.A0k()));
        }
    }

    public static void A05(String str, String str2, Throwable th) {
        Log.w(str, str2, th);
    }
}
