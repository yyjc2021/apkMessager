package com.facebook.common.networkreachability;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C57454Snj;

/* loaded from: classes11.dex */
public abstract class AndroidReachabilityListener {
    public static final C57454Snj Companion = new C57454Snj();
    public final HybridData mHybridData;
    public final NetworkStateInfo networkStateInfo;

    static {
        C20050pB.loadLibrary("android-reachability-announcer");
    }

    private final native HybridData initHybrid(NetworkStateInfo networkStateInfo);

    public final native void networkStateChanged(int i, int i2);
}
