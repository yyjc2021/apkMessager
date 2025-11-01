package com.facebook.messaging.notify.analytics.qpl.sync;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C94354bG;

/* loaded from: classes4.dex */
public final class OpenMessagingSyncPathHybrid {
    public static final C94354bG Companion = new C94354bG();
    public HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("msgr_om_sync");
    }

    public static final native HybridData initHybrid();

    public final native void markMessageDropped(String str, int i, String str2);

    public final native void markRender(String str, int i, boolean z, int i2);

    public final native void markSynced(String str, int i, String str2);

    public final native void setEnabled(boolean z);
}
