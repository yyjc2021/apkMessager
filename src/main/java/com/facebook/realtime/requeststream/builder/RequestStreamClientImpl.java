package com.facebook.realtime.requeststream.builder;

import com.facebook.jni.HybridData;
import com.facebook.realtime.requeststream.api.BaseRequestStreamClient;
import p000X.C20050pB;
import p000X.C203629l7;

/* loaded from: classes5.dex */
public final class RequestStreamClientImpl extends BaseRequestStreamClient {
    public static final C203629l7 Companion = new C203629l7();

    static {
        C20050pB.loadLibrary("rs-builder-jni");
    }

    public RequestStreamClientImpl(HybridData hybridData) {
        super(hybridData);
    }

    public static /* synthetic */ void getTransport$annotations() {
    }

    public String getTransport() {
        return "XPLAT_RS_ALL";
    }
}
