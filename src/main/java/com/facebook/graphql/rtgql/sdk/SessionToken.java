package com.facebook.graphql.rtgql.sdk;

import com.facebook.jni.HybridData;
import p000X.C156057Tr;
import p000X.C20050pB;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class SessionToken {
    public static final C156057Tr Companion = new C156057Tr();
    public static final String TAG = "SessionToken";
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("rtgqlsdk");
    }

    public SessionToken(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }

    public final native void cancel();

    public final HybridData getMHybridData() {
        return this.mHybridData;
    }
}
