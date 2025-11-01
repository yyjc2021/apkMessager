package com.facebook.cameracore.logging.spars.xplatimpl;

import com.facebook.jni.HybridData;
import p000X.AbstractC93764aE;
import p000X.C18O;
import p000X.C19510oB;
import p000X.C20050pB;
import p000X.C201879i2;
import p000X.C24750yX;
import p000X.InterfaceC21930Aco;

/* loaded from: classes5.dex */
public final class XplatSparsLogger {
    public static final C201879i2 Companion = new C201879i2();
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("camera-xplat-spars-jni");
    }

    public XplatSparsLogger(XplatRawEventLogger xplatRawEventLogger) {
        setRawEventLogger(xplatRawEventLogger);
    }

    public static final native boolean consistencyHelperHasError();

    public static final native int consistencyHelperNumProcessedSessions();

    public static final native void debugExpectSessionOpen(String str);

    public static final native void flushAndDestroyConsistencyHelper();

    public static final native void flushConsistencyHelper();

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public static final native HybridData initHybrid();

    public static final XplatSparsLogger makeInstance(InterfaceC21930Aco interfaceC21930Aco) {
        C24750yX.A0G(interfaceC21930Aco, 0);
        return new XplatSparsLogger(new XplatRawEventLogger(interfaceC21930Aco));
    }

    public void logSessionClosure(String str, boolean z) {
        C24750yX.A0G(str, 0);
        logSessionClosureNative(str, z);
    }

    public final native void logSessionClosureNative(String str, boolean z);

    public void logSessionCreation(String str, String str2, String str3, String str4, String str5, boolean z, String str6) {
        AbstractC93764aE.A13(str, str2, str3);
        C18O.A1O(str5, 4, str6);
        logSessionCreationNative(C19510oB.A02(), str, str2, str3, str4, str5, z, str6);
    }

    public final native void logSessionCreationNative(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7);

    public final native void setRawEventLogger(XplatRawEventLogger xplatRawEventLogger);

    public XplatSparsLogger() {
    }

    public static final XplatSparsLogger makeInstance(XplatRawEventLogger xplatRawEventLogger) {
        if (xplatRawEventLogger != null) {
            return new XplatSparsLogger(xplatRawEventLogger);
        }
        return new XplatSparsLogger();
    }

    public static final XplatSparsLogger makeInstance() {
        return new XplatSparsLogger();
    }
}
