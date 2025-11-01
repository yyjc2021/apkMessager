package com.msys.mci;

import com.facebook.msys.mci.NetworkSession;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class networkMCFBridgejniDispatcher {
    static {
        C20050pB.loadLibrary("networkMCFBridgejni");
    }

    public static native String MCICreateCopyOfSandboxDomainNative();

    public static native void MCIGlobalInjectMCINetworkSessionNative(NetworkSession networkSession);

    public static native void MCISetSandboxDomainNative(String str);
}
