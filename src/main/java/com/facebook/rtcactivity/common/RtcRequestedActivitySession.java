package com.facebook.rtcactivity.common;

import com.facebook.jni.HybridData;
import java.util.Set;
import p000X.C20050pB;
import p000X.C203839m4;

/* loaded from: classes5.dex */
public final class RtcRequestedActivitySession {
    public static final C203839m4 Companion = new C203839m4();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("rtcactivity");
    }

    public RtcRequestedActivitySession(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public native Set getAcceptedPeers();

    public native Set getDeclinedPeers();

    public native Set getPeers();

    public native StartResponseDetails getStartResponseDetails(String str);

    public native Set getWaitingForPeers();
}
