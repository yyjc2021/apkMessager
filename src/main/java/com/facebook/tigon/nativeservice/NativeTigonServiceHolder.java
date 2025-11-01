package com.facebook.tigon.nativeservice;

import com.facebook.jni.HybridData;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.facebook.tigon.nativeservice.common.NativePlatformContextHolder;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C81273q0;

/* loaded from: classes2.dex */
public final class NativeTigonServiceHolder extends TigonServiceHolder {
    public static final C81273q0 Companion = new C81273q0();

    static {
        C20050pB.loadLibrary("fb");
        C20050pB.loadLibrary("tigonnativeservice");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeTigonServiceHolder(TigonServiceHolder tigonServiceHolder, NativePlatformContextHolder nativePlatformContextHolder) {
        super(null);
        C24750yX.A0G(tigonServiceHolder, 1);
        C24750yX.A0G(nativePlatformContextHolder, 2);
        this.mHybridData = initHybrid(tigonServiceHolder, nativePlatformContextHolder);
    }

    private final native HybridData initHybrid(TigonServiceHolder tigonServiceHolder, NativePlatformContextHolder nativePlatformContextHolder);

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
