package com.deidentified.ohai.tigon;

import com.facebook.jni.HybridData;
import com.facebook.tigon.iface.TigonServiceHolder;
import dalvik.annotation.optimization.NeverInline;
import p000X.C18M;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C85183xk;

/* loaded from: classes3.dex */
public final class TigonOhaiServiceHolder extends TigonServiceHolder {
    public static final C85183xk Companion = new C85183xk();

    static {
        C20050pB.loadLibrary("tigonohaiserviceholder-jni");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TigonOhaiServiceHolder(TigonServiceHolder tigonServiceHolder, String str, String str2) {
        this(tigonServiceHolder, str, str2, str2);
        C24750yX.A0G(tigonServiceHolder, 1);
    }

    public static final native HybridData initHybrid(TigonServiceHolder tigonServiceHolder, String str, String str2, String str3);

    @Override // com.facebook.tigon.iface.TigonServiceHolder
    public String generateBugReport() {
        return C18M.A00(878);
    }

    @Override // com.facebook.tigon.iface.TigonServiceHolder
    public boolean setInAppProxyHostAndPort(String str, int i, String str2) {
        return false;
    }

    @Override // com.facebook.tigon.iface.TigonServiceHolder
    public void setSystemProxyHostAndPort(String str, int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public TigonOhaiServiceHolder(TigonServiceHolder tigonServiceHolder, String str, String str2, String str3) {
        super(initHybrid(tigonServiceHolder, str, str2, str3));
        C24750yX.A0G(tigonServiceHolder, 1);
    }
}
