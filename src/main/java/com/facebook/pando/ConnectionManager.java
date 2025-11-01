package com.facebook.pando;

import com.facebook.jni.HybridClassBase;
import p000X.C20050pB;
import p000X.C47268MfH;

/* loaded from: classes9.dex */
public final class ConnectionManager extends HybridClassBase {
    public static final C47268MfH Companion = new C47268MfH();

    static {
        C20050pB.loadLibrary("pando-connection-jni");
    }

    public ConnectionManager() {
        initHybrid();
    }

    private final native void initHybrid();
}
