package com.facebook.cameracore.logging.spars.xplatimpl;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C201869i1;
import p000X.C24750yX;
import p000X.InterfaceC21930Aco;

/* loaded from: classes5.dex */
public final class XplatRawEventLogger {
    public static final C201869i1 Companion = new C201869i1();
    public final InterfaceC21930Aco logWriter;
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("camera-xplat-spars-jni");
    }

    public XplatRawEventLogger(InterfaceC21930Aco interfaceC21930Aco) {
        C24750yX.A0G(interfaceC21930Aco, 1);
        this.logWriter = interfaceC21930Aco;
        this.mHybridData = initHybrid();
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid();

    public final void logEvent(String str, String str2) {
        this.logWriter.logEvent(str, str2);
    }
}
