package com.facebook.realtime.requeststream.builder.dgw;

import com.facebook.distribgw.client.DGWClient;
import com.facebook.distribgw.client.RequestOptions;
import com.facebook.jni.HybridData;
import com.facebook.realtime.requeststream.builder.RequestStreamBuilder;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC93764aE;
import p000X.C20050pB;
import p000X.C203639l8;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class RequestStreamDGWBuilder extends RequestStreamBuilder {
    public static final C203639l8 Companion = new C203639l8();

    static {
        C20050pB.loadLibrary("rs-dgw-builder-jni");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestStreamDGWBuilder(DGWClient dGWClient, int i, String str, String str2, String str3, ScheduledExecutorService scheduledExecutorService) {
        super(initHybrid(dGWClient, i, str, str2, str3, scheduledExecutorService));
        AbstractC93764aE.A0k(1, dGWClient, str, str2);
        C24750yX.A0G(scheduledExecutorService, 6);
    }

    public static final native HybridData initHybrid(DGWClient dGWClient, int i, String str, String str2, String str3, ScheduledExecutorService scheduledExecutorService);

    public final native RequestStreamDGWBuilder withDGWRequestOptions(RequestOptions requestOptions);

    public final native RequestStreamDGWBuilder withDGWStreamWriterConfig(DGWWriterConfig dGWWriterConfig);

    public final native RequestStreamDGWBuilder withStreamGroupDecider(StreamGroupDecider streamGroupDecider);
}
