package com.facebook.common.dextricks.classid;

import android.os.Build;
import android.util.Log;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.mapbox.mapboxsdk.C0424R;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import p000X.AnonymousClass001;
import p000X.C20050pB;

/* loaded from: classes.dex */
public class ClassId {
    public static Field javaLangClass_dexCache;
    public static Field javaLangClass_dexClassDefIndex;
    public static Method javaLangClass_getDexClassDefIndex;
    public static Field javaLangDexCache_dexFile;
    public static final ConcurrentHashMap sDexKeyToDexSignature;
    public static final boolean sInitialized;

    static {
        boolean z;
        boolean z2 = false;
        try {
            C20050pB.loadLibrary("classid");
            z = true;
        } catch (UnsatisfiedLinkError e) {
            Log.w("ClassId", "Failed to load native library", e);
            z = false;
        }
        sDexKeyToDexSignature = new ConcurrentHashMap(0, 0.9f);
        if (z) {
            synchronized (ClassId.class) {
                try {
                    Field declaredField = Class.class.getDeclaredField("dexClassDefIndex");
                    Field declaredField2 = Class.class.getDeclaredField("dexCache");
                    Class<?> cls = Class.forName("java.lang.DexCache");
                    declaredField.setAccessible(true);
                    declaredField2.setAccessible(true);
                    javaLangClass_dexClassDefIndex = declaredField;
                    javaLangClass_dexCache = declaredField2;
                    javaLangDexCache_dexFile = AnonymousClass001.A0r(cls, "dexFile");
                    getClassDef(ClassId.class);
                    if (getDexSignature(ClassId.class) == 0) {
                        throw AnonymousClass001.A0p();
                    }
                } catch (Exception unused) {
                    z2 = false;
                }
            }
            z2 = true;
        }
        sInitialized = z2;
    }

    public static native int getSignatureFromDexFile_10_0_0(long j);

    public static native int getSignatureFromDexFile_11_0_0(long j);

    public static native int getSignatureFromDexFile_8_0_0(long j);

    public static native int getSignatureFromDexFile_8_1_0(long j);

    public static native int getSignatureFromDexFile_9_0_0(long j);

    public static int getClassDef(Class cls) {
        try {
            Field field = javaLangClass_dexClassDefIndex;
            if (field != null) {
                return ((Integer) field.get(cls)).intValue();
            }
            Method method = javaLangClass_getDexClassDefIndex;
            if (method != null) {
                return AnonymousClass001.A02(method.invoke(cls, null));
            }
            throw new IllegalStateException();
        } catch (Exception e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public static long getClassId(Class cls) {
        if (sInitialized) {
            return (getDexSignature(cls) & KeyPairVersion.UINT32MAX) | (getClassDef(cls) << 32);
        }
        return -1L;
    }

    public static int getDexSignature(Class cls) throws IllegalAccessException, IllegalArgumentException {
        int signatureFromDexFile_9_0_0;
        try {
            if (javaLangDexCache_dexFile == null) {
                throw new IllegalStateException();
            }
            Object obj = javaLangClass_dexCache.get(cls);
            if (obj == null) {
                return 0;
            }
            ConcurrentHashMap concurrentHashMap = sDexKeyToDexSignature;
            Number numberValueOf = (Number) concurrentHashMap.get(obj);
            if (numberValueOf == null) {
                long j = javaLangDexCache_dexFile.getLong(obj);
                switch (Build.VERSION.SDK_INT) {
                    case 28:
                        signatureFromDexFile_9_0_0 = getSignatureFromDexFile_9_0_0(j);
                        break;
                    case 29:
                        signatureFromDexFile_9_0_0 = getSignatureFromDexFile_10_0_0(j);
                        break;
                    case 30:
                    case 31:
                    case 32:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    case 34:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                        signatureFromDexFile_9_0_0 = getSignatureFromDexFile_11_0_0(j);
                        break;
                    default:
                        signatureFromDexFile_9_0_0 = 0;
                        break;
                }
                numberValueOf = Integer.valueOf(signatureFromDexFile_9_0_0);
                concurrentHashMap.put(obj, numberValueOf);
            }
            return numberValueOf.intValue();
        } catch (IOException | IllegalAccessException | InvocationTargetException e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
