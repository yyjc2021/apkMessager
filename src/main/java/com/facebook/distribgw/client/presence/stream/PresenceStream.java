package com.facebook.distribgw.client.presence.stream;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C52977Pwf;

/* loaded from: classes10.dex */
public final class PresenceStream {
    public static final C52977Pwf Companion = new C52977Pwf();
    public HybridData mHybridData;

    static {
        C20050pB.loadLibrary("presence-stream-jni");
    }

    public PresenceStream(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public final native void closeStream();

    public final native void publish(String str, PresenceStreamSendCallback presenceStreamSendCallback);
}
