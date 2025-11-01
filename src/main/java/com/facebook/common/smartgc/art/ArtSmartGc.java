package com.facebook.common.smartgc.art;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import p000X.AbstractC103504si;
import p000X.AbstractC17240jy;
import p000X.AbstractC28831Gk;
import p000X.AnonymousClass001;
import p000X.C20050pB;
import p000X.C3It;
import p000X.C71163Pb;
import p000X.U6R;
import p000X.UAC;

/* loaded from: classes2.dex */
public class ArtSmartGc implements UAC {
    public static final boolean CAN_RUN_ON_THIS_PLATFORM;
    public static final Object LOCK;
    public static String sDataDir;
    public static Boolean sHadErrorInitalizing;
    public static boolean sSetUpHookInited;
    public static C3It sSetupSmartGcConfig;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b  */
    static {
        boolean z;
        if (AbstractC17240jy.A00) {
            z = Build.VERSION.SDK_INT <= 28;
        }
        CAN_RUN_ON_THIS_PLATFORM = z;
        LOCK = AnonymousClass001.A0S();
    }

    public static native void nativeBadTimeToDoGc(boolean z, boolean z2, boolean z3);

    public static native String nativeGetErrorMessage();

    public static native boolean nativeInitialize(String str, int i, int i2, int i3, boolean z, boolean z2);

    public static native void nativeNotAsBadTimeToDoGc();

    public static boolean validateAndInitIfIsPlatformSupported() {
        if (sHadErrorInitalizing == null) {
            synchronized (LOCK) {
                if (sHadErrorInitalizing == null) {
                    if (sDataDir == null) {
                        throw AnonymousClass001.A0P("setupHook must be called first");
                    }
                    try {
                        C20050pB.loadLibrary("artsmartgc");
                        int[] iArrA00 = AbstractC103504si.A00("(HeapTaskDaemon)", "(GCDaemon)", "(HeapTrimmerDaem)");
                        sHadErrorInitalizing = Boolean.valueOf(!nativeInitialize(sDataDir, iArrA00[0], iArrA00[1], iArrA00[2], false, false));
                    } catch (UnsatisfiedLinkError e) {
                        Log.e("ArtSmartGc", "Cannot Init ART Smart GC", e);
                        sHadErrorInitalizing = true;
                    }
                }
            }
        }
        return !sHadErrorInitalizing.booleanValue();
    }

    @Override // p000X.UAC
    public /* bridge */ /* synthetic */ void badTimeToDoGc(U6R u6r) {
        C71163Pb c71163Pb = (C71163Pb) u6r;
        if (validateAndInitIfIsPlatformSupported()) {
            nativeBadTimeToDoGc(c71163Pb.A00, c71163Pb.A02, c71163Pb.A01);
        }
    }

    @Override // p000X.UAC
    public void notAsBadTimeToDoGc() {
        if (validateAndInitIfIsPlatformSupported()) {
            nativeNotAsBadTimeToDoGc();
        }
    }

    @Override // p000X.UAC
    public void setUpHook(Context context, C3It c3It) {
        if (sSetUpHookInited) {
            return;
        }
        sDataDir = AbstractC28831Gk.A00(context).AZT(null, 1658227862).getAbsolutePath();
        sSetupSmartGcConfig = new C3It();
        sSetUpHookInited = true;
    }
}
