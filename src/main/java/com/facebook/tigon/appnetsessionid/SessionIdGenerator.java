package com.facebook.tigon.appnetsessionid;

import com.facebook.jni.HybridData;
import com.facebook.tigon.analyticslog.AppNetSessionIdLogger;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.C18N;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C2mP;
import p000X.C59372mQ;

/* loaded from: classes2.dex */
public final class SessionIdGenerator {
    public static final C2mP Companion = new C2mP();
    public volatile C59372mQ latestSessionId;
    public final HybridData mHybridData = initHybrid();
    public final ArrayList sessionIdListeners = new ArrayList();

    static {
        C20050pB.loadLibrary("appnetsessionid");
    }

    public SessionIdGenerator() {
        initializeSessionIdGenerator();
    }

    private final native HybridData initHybrid();

    private final native void initializeSessionIdGenerator();

    private final void publishNewSessionId(String str, String str2, String str3, long j, long j2, long j3) {
        C59372mQ c59372mQ = new C59372mQ(str, str2, str3);
        this.latestSessionId = c59372mQ;
        Iterator it = this.sessionIdListeners.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            ((AppNetSessionIdLogger) C18N.A0o(it)).A00(c59372mQ);
        }
    }

    public final native void clearLocationId();

    public final native void onBackground();

    public final native void onForeground();

    public final native void onNetworkChange();

    public final native void onSessionChange();

    public final native String updateAndGetLocationId();
}
