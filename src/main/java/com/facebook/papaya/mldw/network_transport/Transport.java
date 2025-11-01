package com.facebook.papaya.mldw.network_transport;

import com.facebook.jni.HybridData;
import com.facebook.papaya.mldw.ITransport;
import com.facebook.tigon.iface.TigonServiceHolder;
import p000X.AnonymousClass001;
import p000X.C118645iN;
import p000X.C20050pB;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class Transport extends ITransport {
    public static final C118645iN Companion = new C118645iN();

    static {
        C20050pB.loadLibrary("papaya-mldw-network_transport");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Transport(TigonServiceHolder tigonServiceHolder, String str, String str2) {
        C24750yX.A0G(tigonServiceHolder, 1);
        HybridData hybridDataInitHybrid = initHybrid(tigonServiceHolder, str, "");
        if (hybridDataInitHybrid == null) {
            throw AnonymousClass001.A0P("initHybrid shouldn't be null");
        }
        super(hybridDataInitHybrid);
    }

    public static final native HybridData initHybrid(TigonServiceHolder tigonServiceHolder, String str, String str2);
}
