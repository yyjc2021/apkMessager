package com.facebook.pando;

import com.facebook.jni.HybridData;
import com.facebook.pando.IPandoGraphQLService;
import p000X.C20050pB;
import p000X.C4TT;

/* loaded from: classes3.dex */
public final class PandoToken implements IPandoGraphQLService.Token {
    public static final C4TT Companion = new C4TT();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("pando-graphql-jni");
    }

    public PandoToken(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    @Override // p000X.InterfaceC44248KtU
    public native void cancel();
}
