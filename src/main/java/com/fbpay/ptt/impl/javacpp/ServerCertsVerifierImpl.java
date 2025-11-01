package com.fbpay.ptt.impl.javacpp;

import com.facebook.jni.HybridData;
import java.util.List;
import p000X.C18N;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class ServerCertsVerifierImpl {
    public HybridData mHybridData;

    static {
        C20050pB.loadLibrary("fbpayptt-android");
    }

    public ServerCertsVerifierImpl(int i) {
    }

    public static native HybridData initHybrid();

    private native String verifyCerts(String[] strArr);

    public String verifyCerts(List list) {
        return verifyCerts(C18N.A1b(list, 0));
    }

    public ServerCertsVerifierImpl() {
        this.mHybridData = initHybrid();
    }
}
