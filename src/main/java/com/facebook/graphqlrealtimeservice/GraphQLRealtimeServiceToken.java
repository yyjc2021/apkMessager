package com.facebook.graphqlrealtimeservice;

import com.facebook.graphqlrealtimeservice.interfaces.GraphQLRealtimeService;
import com.facebook.jni.HybridData;
import p000X.C17950lL;
import p000X.C47158MdN;

/* loaded from: classes9.dex */
public final class GraphQLRealtimeServiceToken implements GraphQLRealtimeService.Token {
    public static final C47158MdN Companion = new C47158MdN();
    public final HybridData mHybridData;

    static {
        C17950lL.loadLibrary("graphqlrealtimeservice-jni");
    }

    public GraphQLRealtimeServiceToken(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService.Token, p000X.InterfaceC44248KtU
    public native void cancel();
}
