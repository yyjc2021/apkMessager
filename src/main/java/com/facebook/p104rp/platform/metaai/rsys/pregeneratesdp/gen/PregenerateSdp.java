package com.facebook.p104rp.platform.metaai.rsys.pregeneratesdp.gen;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C203679lC;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class PregenerateSdp {
    public static final C203679lC Companion = new C203679lC();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("pregensdp");
    }

    public PregenerateSdp(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }

    public static final native HybridData initHybrid0(int i, long j);

    public final native boolean equals(PregenerateSdp pregenerateSdp);

    public final native PregenerateSdpData getData();
}
