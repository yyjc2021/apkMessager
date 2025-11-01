package com.facebook.hybridlogsink;

import com.facebook.jni.HybridData;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import p000X.C20050pB;
import p000X.C209699yQ;

/* loaded from: classes5.dex */
public final class HybridLogSink {
    public static final C209699yQ Companion = new C209699yQ();
    public final HybridData mHybridData = initHybrid(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);

    static {
        C20050pB.loadLibrary("hybridlogsinkjni");
    }

    public static final native HybridData initHybrid(int i);

    public final native String[] getLogMessages();
}
