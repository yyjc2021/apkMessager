package com.facebook.messaging.analytics.search.universal.qpllatency;

import com.facebook.jni.HybridData;
import p000X.C113255Ta;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public final class QPLSearchLatencyLoggingJni {
    public static final C113255Ta Companion = new C113255Ta();
    public HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("search-qpllogger");
    }

    public static final native HybridData initHybrid();

    public final native void cacheQueryEnd(int i, String str, int i2);

    public final native void cacheQueryRender(int i, int i2);

    public final native void cacheQueryStart(int i, String str);

    public final native void endCurrentFlow(String str);

    public final native void endFlow(int i, String str);

    public final native void failFlow(int i);

    public final native void networkQueryEnd(int i, String str, int i2);

    public final native void networkQueryRender(int i, int i2);

    public final native void networkQueryRenderWithDataSource(int i, int i2, String str);

    public final native void networkQueryRenderWithEndpoint(int i, int i2, String str);

    public final native void networkQueryRenderWithEndpointAndDataSource(int i, int i2, String str, String str2);

    public final native void networkQueryStart(int i, String str);

    public final native int startFlow(int i, String str, int i2, String str2, String str3);
}
