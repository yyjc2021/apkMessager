package com.facebook.tigon.tigonligerserviceholder;

import com.facebook.jni.HybridData;
import com.facebook.proxygen.EventBase;
import com.facebook.proxygen.HTTPClient;
import com.facebook.proxygen.NetworkStatusMonitor;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.facebook.tigon.internal.TigonCrashReporter;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C59422mc;

/* loaded from: classes2.dex */
public final class TigonLigerServiceHolder extends TigonServiceHolder {
    public static final C59422mc Companion = new C59422mc();

    static {
        C20050pB.loadLibrary("tigonligerserviceholder-jni");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TigonLigerServiceHolder(EventBase eventBase, HTTPClient hTTPClient, NetworkStatusMonitor networkStatusMonitor, TigonCrashReporter tigonCrashReporter, boolean z, String[] strArr, boolean z2, boolean z3) {
        super(initHybrid(eventBase, hTTPClient, networkStatusMonitor, tigonCrashReporter, z, strArr, z2, z3));
        C24750yX.A0G(eventBase, 1);
        C24750yX.A0G(hTTPClient, 2);
        C24750yX.A0G(strArr, 6);
    }

    public static final native HybridData initHybrid(EventBase eventBase, HTTPClient hTTPClient, NetworkStatusMonitor networkStatusMonitor, TigonCrashReporter tigonCrashReporter, boolean z, String[] strArr, boolean z2, boolean z3);

    @Override // com.facebook.tigon.iface.TigonServiceHolder
    public String generateBugReport() {
        return "Unsupported.";
    }

    @Override // com.facebook.tigon.iface.TigonServiceHolder
    public boolean setInAppProxyHostAndPort(String str, int i, String str2) {
        return false;
    }

    @Override // com.facebook.tigon.iface.TigonServiceHolder
    public void setSystemProxyHostAndPort(String str, int i) {
    }
}
