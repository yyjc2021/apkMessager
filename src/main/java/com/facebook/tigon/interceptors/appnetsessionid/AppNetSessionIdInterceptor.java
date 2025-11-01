package com.facebook.tigon.interceptors.appnetsessionid;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.jni.HybridData;
import com.facebook.tigon.appnetsessionid.SessionIdGenerator;
import com.facebook.tigon.interceptors.RequestInterceptor;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C16320gt;
import p000X.C16390h0;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2mN;

/* loaded from: classes2.dex */
public final class AppNetSessionIdInterceptor extends RequestInterceptor {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(AppNetSessionIdInterceptor.class, "sessionIdGenerator", "getSessionIdGenerator()Lcom/facebook/tigon/appnetsessionid/SessionIdGenerator;")};
    public static final C2mN Companion = new C2mN();
    public final C273418w sessionIdGenerator$delegate = C273518x.A00(66137);

    static {
        C20050pB.loadLibrary("appnetsessionidinterceptor");
    }

    public AppNetSessionIdInterceptor() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        C16390h0 c16390h0A01 = C16320gt.A01(contextA00);
        this.mHybridData = initHybrid((SessionIdGenerator) this.sessionIdGenerator$delegate.A00.get(), c16390h0A01.A48, c16390h0A01.A47, c16390h0A01.A4b);
    }

    public static final native HybridData initHybrid(SessionIdGenerator sessionIdGenerator, boolean z, boolean z2, boolean z3);
}
