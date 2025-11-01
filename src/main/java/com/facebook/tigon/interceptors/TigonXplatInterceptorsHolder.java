package com.facebook.tigon.interceptors;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C2m0;

/* loaded from: classes2.dex */
public class TigonXplatInterceptorsHolder {
    public static final C2m0 Companion = new C2m0();
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("tigoninterceptors");
    }

    public static final native HybridData initHybrid();

    public final native void registerRequestInterceptor(RequestInterceptor requestInterceptor);

    public final native void registerResponseInterceptor(ResponseInterceptor responseInterceptor);
}
