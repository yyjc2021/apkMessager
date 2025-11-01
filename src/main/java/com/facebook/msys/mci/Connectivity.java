package com.facebook.msys.mci;

import com.facebook.common.network.FbNetworkManager;
import p000X.AnonymousClass001;
import p000X.C1SO;
import p000X.C1US;
import p000X.C24750yX;
import p000X.C27U;
import p000X.C31191Rr;

/* loaded from: classes2.dex */
public class Connectivity {
    public static C31191Rr sConnectivityHandler;
    public static boolean sInitialized;

    static {
        C1US.A00();
    }

    public static synchronized void ensureInitialized() {
        if (sConnectivityHandler == null) {
            throw AnonymousClass001.A0P("Connectivity is not initialized");
        }
    }

    public static int getDgwState(String str) {
        ensureInitialized();
        C31191Rr c31191Rr = sConnectivityHandler;
        C24750yX.A0G(str, 0);
        return ((C1SO) c31191Rr.A01.A00.get()).A00(str) != 1 ? 2 : 1;
    }

    public static synchronized int getMqttState() {
        ensureInitialized();
        return ((C27U) sConnectivityHandler.A00.A00.get()).A03() ? 1 : 2;
    }

    public static synchronized int getNetworkState() {
        ensureInitialized();
        return ((FbNetworkManager) sConnectivityHandler.A02.A00.get()).A0R() ? 1 : 2;
    }

    public static native void nativeInitialize();
}
