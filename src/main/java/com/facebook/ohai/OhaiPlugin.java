package com.facebook.ohai;

import com.facebook.jni.HybridData;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mci.NetworkSession;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C2RV;

/* loaded from: classes2.dex */
public final class OhaiPlugin {
    public static final C2RV Companion = new C2RV();
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("msysohai-jni");
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public static final native HybridData initHybrid();

    private final native void registerSessionHybrid(Object obj, String str, double d, double d2, boolean z, double d3, boolean z2, String str2, boolean z3, String str3, double d4, boolean z4, boolean z5);

    private final native void unregisterSessionHybrid(Object obj);

    public final void register(Mailbox mailbox, String str, double d, double d2, boolean z, double d3, boolean z2, String str2, boolean z3, String str3, double d4, boolean z4, boolean z5) {
        C24750yX.A0G(mailbox, 0);
        C24750yX.A0G(str, 1);
        C24750yX.A0G(str2, 7);
        C24750yX.A0G(str3, 9);
        registerSessionHybrid(mailbox, str, d, d2, z, d3, z2, str2, z3, str3, d4, z4, z5);
    }

    public final void unregister(NetworkSession networkSession) {
        C24750yX.A0G(networkSession, 0);
        unregisterSessionHybrid(networkSession);
    }
}
