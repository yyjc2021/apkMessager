package com.facebook.common.dextricks;

import android.content.Context;
import android.os.Build;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.reflect.Array;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public final class MemoryReductionHack {
    public static final String TAG = "MemoryReductionHack";

    public static Object getDexPathList(BaseDexClassLoader baseDexClassLoader) {
        return AnonymousClass001.A0s(BaseDexClassLoader.class, "pathList").get(baseDexClassLoader);
    }

    public static File getFileOrZip(Object obj, int i) {
        if (i <= 22) {
            try {
                return (File) AnonymousClass001.A0s(obj.getClass(), "file").get(obj);
            } catch (NoSuchFieldException unused) {
            }
        }
        return (File) AnonymousClass001.A0s(obj.getClass(), ServerW3CShippingAddressConstants.POSTAL_CODE).get(obj);
    }

    public static Object getDexElementsArray(Object obj) {
        return AnonymousClass001.A0s(obj.getClass(), "dexElements").get(obj);
    }

    public static Object getField(Object obj, Class cls, String str) {
        return AnonymousClass001.A0s(cls, str).get(obj);
    }

    public static void removeZipFromPathClassLoader(String str, PathClassLoader pathClassLoader) throws IllegalAccessException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Object dexElementsArray = getDexElementsArray(getDexPathList(pathClassLoader));
        int length = Array.getLength(dexElementsArray);
        int i = Build.VERSION.SDK_INT;
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = Array.get(dexElementsArray, i2);
            File fileOrZip = getFileOrZip(obj, i);
            if (fileOrZip != null && str.equals(fileOrZip.getPath())) {
                Class<?> cls = obj.getClass();
                AnonymousClass001.A0s(cls, "initialized").set(obj, AnonymousClass001.A0K());
                return;
            }
        }
        AbstractC10760Rg.A1F("Could not find zipFile entry corresponding to path ", str, TAG);
    }

    public static void setField(Object obj, Class cls, String str, Object obj2) throws IllegalAccessException, IllegalArgumentException {
        AnonymousClass001.A0s(cls, str).set(obj, obj2);
    }

    public static void freeApkZip(Context context) {
    }
}
