package com.facebook.common.binderhooker;

import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.Parcel;
import java.lang.reflect.Field;
import p000X.AbstractC16300go;
import p000X.AnonymousClass001;
import p000X.C09990Nr;
import p000X.C20050pB;

/* loaded from: classes.dex */
public final class NativeBinderHooker {
    public static final Field FIELD_Parcel_mNativePtr;

    /* renamed from: ML */
    public static final C09990Nr f3511ML;
    public static final boolean PLATFORM_SUPPORTED;

    public static long fromNativeWriteBinderToParcelAndReturnParcelPtr(Object obj) {
        new Object[1][0] = obj != null ? obj.toString() : "<null binder>";
        try {
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.setDataPosition(0);
            parcelObtain.writeStrongBinder((IBinder) obj);
            parcelObtain.setDataPosition(0);
            return getParcelNativePtr(parcelObtain);
        } catch (ClassCastException | IllegalAccessException e) {
            f3511ML.A0C(e, "Failed to write binder to parcel and return", new Object[0]);
            return -1L;
        }
    }

    public static native int nativeCallOriginalBinderOnTransact(long j, int i, long j2, long j3, int i2);

    public static native long nativeHookBinder(Object obj, Object obj2);

    public static native boolean nativeSetupBinderHooker();

    public static native boolean nativeUnhookBinder(long j);

    /* JADX WARN: Removed duplicated region for block: B:19:0x002c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        boolean z;
        C09990Nr c09990NrA00 = C09990Nr.A00("NativeBinderHooker");
        f3511ML = c09990NrA00;
        boolean z2 = true;
        if (AbstractC16300go.A00) {
            try {
                C20050pB.loadLibrary("binderhookerjni");
                z = true;
            } catch (UnsatisfiedLinkError e) {
                f3511ML.A05("Can't load Binder hooker lib", e);
            }
            Field fieldA0r = null;
            if (z) {
                try {
                    fieldA0r = AnonymousClass001.A0r(Parcel.class, "mNativePtr");
                } catch (NoSuchFieldException e2) {
                    f3511ML.A05("Can't find Parcel mNativePtr", e2);
                    z2 = false;
                }
                z &= z2;
            }
            FIELD_Parcel_mNativePtr = fieldA0r;
            PLATFORM_SUPPORTED = z;
        }
        c09990NrA00.A08("Binder hooking is not currently supported on Android %d.", AnonymousClass001.A1Z(Build.VERSION.SDK_INT));
        z = false;
        Field fieldA0r2 = null;
        if (z) {
        }
        FIELD_Parcel_mNativePtr = fieldA0r2;
        PLATFORM_SUPPORTED = z;
    }

    public static long getParcelNativePtr(Parcel parcel) throws IllegalAccessException {
        Field field = FIELD_Parcel_mNativePtr;
        if (field == null) {
            throw new IllegalAccessException();
        }
        if (parcel == null) {
            return 0L;
        }
        return field.getLong(parcel);
    }

    public static boolean isSupported() {
        return PLATFORM_SUPPORTED;
    }

    public static int callOriginalBinderOnTransact(long j, int i, Parcel parcel, Parcel parcel2, int i2) {
        int iNativeCallOriginalBinderOnTransact = 523;
        if (!isSupported()) {
            return 523;
        }
        try {
            iNativeCallOriginalBinderOnTransact = nativeCallOriginalBinderOnTransact(j, i, getParcelNativePtr(parcel), getParcelNativePtr(parcel2), i2);
            return iNativeCallOriginalBinderOnTransact;
        } catch (IllegalAccessException e) {
            f3511ML.A05("Call original binder on transact failed", e);
            return iNativeCallOriginalBinderOnTransact;
        }
    }

    public static long hookBinder(Binder binder, BinderHook binderHook) {
        if (isSupported()) {
            return nativeHookBinder(binder, binderHook);
        }
        return 0L;
    }
}
