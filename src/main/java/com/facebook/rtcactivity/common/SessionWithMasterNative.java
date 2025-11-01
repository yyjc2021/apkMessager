package com.facebook.rtcactivity.common;

import com.facebook.jni.HybridData;
import java.util.Set;
import p000X.C20050pB;
import p000X.C203849m5;

/* loaded from: classes5.dex */
public final class SessionWithMasterNative implements SessionWithMaster {
    public static final C203849m5 Companion = new C203849m5();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("rtcactivity");
    }

    public SessionWithMasterNative(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    @Override // com.facebook.rtcactivity.common.SessionWithMaster
    public native String getMasterUserId();

    @Override // com.facebook.rtcactivity.common.SessionWithMaster
    public native Set getParticipants();
}
