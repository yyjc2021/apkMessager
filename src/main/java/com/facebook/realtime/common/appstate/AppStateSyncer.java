package com.facebook.realtime.common.appstate;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.EnumC96494fX;

/* loaded from: classes2.dex */
public class AppStateSyncer {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("appstatesyncer_jni");
    }

    public AppStateSyncer(AppStateGetter appStateGetter) {
        this.mHybridData = initHybrid(appStateGetter);
    }

    public static native HybridData initHybrid(AppStateGetter appStateGetter);

    private native void notifyForegroundStateChange(int i);

    public native void notifyBandwidthChange(long j, long j2);

    public void notifyForegroundStateChange(EnumC96494fX enumC96494fX) {
        notifyForegroundStateChange(enumC96494fX.value);
    }

    public native void notifyNetworkStateChange(boolean z);

    public native void notifyNewInterface(long j, int i, String str);
}
