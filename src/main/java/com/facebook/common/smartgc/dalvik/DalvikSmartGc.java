package com.facebook.common.smartgc.dalvik;

import android.content.Context;
import p000X.AbstractC17240jy;
import p000X.AnonymousClass001;
import p000X.C20050pB;
import p000X.C3It;
import p000X.U6R;
import p000X.UAC;

/* loaded from: classes11.dex */
public class DalvikSmartGc implements UAC {
    public static final boolean CAN_RUN_ON_THIS_PLATFORM;
    public static final boolean HAD_ERROR_INITING;

    static {
        boolean z;
        boolean z2 = AbstractC17240jy.A00;
        CAN_RUN_ON_THIS_PLATFORM = !z2;
        if (z2) {
            z = false;
        } else {
            C20050pB.loadLibrary("dalviksmartgc");
            z = !nativeInitialize();
        }
        HAD_ERROR_INITING = z;
    }

    public static native void nativeBadTimeToDoGc(boolean z, int i, boolean z2, boolean z3, boolean z4);

    public static native void nativeConcurrentGc(boolean z, int i);

    public static native String nativeGetErrorMessage();

    public static native boolean nativeInitialize();

    public static native void nativeManualGcComplete();

    public static native void nativeManualGcConcurrent();

    public static native void nativeManualGcForAlloc();

    public static native void nativeNotAsBadTimeToDoGc();

    @Override // p000X.UAC
    public /* bridge */ /* synthetic */ void badTimeToDoGc(U6R u6r) {
        if (!CAN_RUN_ON_THIS_PLATFORM) {
            throw AnonymousClass001.A0P("This platform is not supported");
        }
        throw AnonymousClass001.A0R("disableGcConcurrent");
    }

    @Override // p000X.UAC
    public void notAsBadTimeToDoGc() {
        if (!CAN_RUN_ON_THIS_PLATFORM) {
            throw AnonymousClass001.A0P("This platform is not supported");
        }
        nativeNotAsBadTimeToDoGc();
    }

    @Override // p000X.UAC
    public void setUpHook(Context context, C3It c3It) {
    }
}
