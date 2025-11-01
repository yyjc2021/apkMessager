package com.facebook.realtime.requeststream;

import com.facebook.distribgw.client.DGWClient;
import com.facebook.jni.HybridData;
import com.facebook.realtime.common.appstate.AppStateGetter;
import com.facebook.realtime.common.appstate.AppStateSyncer;
import com.facebook.realtime.common.network.NetworkDetailedStateGetter;
import com.facebook.realtime.common.streamid.RSStreamIdProvider;
import com.facebook.realtime.mqttprotocol.MQTTProtocolImp;
import com.facebook.realtime.requeststream.api.BaseRequestStreamClient;
import com.facebook.realtime.requeststream.api.StreamOptions;
import com.facebook.realtime.requeststream.builder.dgw.StreamGroupDecider;
import com.facebook.realtime.requeststream.streameventhandler.StreamEventHandler;
import com.facebook.realtime.requeststream.streamref.NativeStream;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p000X.C20050pB;
import p000X.InterfaceC12750aj;

/* loaded from: classes4.dex */
public abstract class RequestStreamClient extends BaseRequestStreamClient {
    public static final RequestStreamClient $redex_init_class = null;
    public String mAccountId;
    public String mActorId;
    public InterfaceC12750aj mStreamOptionsProvider;

    static {
        C20050pB.loadLibrary("requeststream-jni");
    }

    public static native HybridData initHybrid(MQTTProtocolImp mQTTProtocolImp, ScheduledExecutorService scheduledExecutorService, AppStateGetter appStateGetter, AppStateSyncer appStateSyncer, boolean z, NetworkDetailedStateGetter networkDetailedStateGetter, RSStreamIdProvider rSStreamIdProvider, E2ELogging e2ELogging, String str, String str2, String str3, boolean z2, boolean z3, boolean z4, String str4, boolean z5, boolean z6, boolean z7);

    public static native HybridData initHybridDGW(DGWClient dGWClient, String str, int i, String str2, String str3, ScheduledExecutorService scheduledExecutorService, AppStateGetter appStateGetter, AppStateSyncer appStateSyncer, boolean z, NetworkDetailedStateGetter networkDetailedStateGetter, RSStreamIdProvider rSStreamIdProvider, E2ELogging e2ELogging, StreamGroupDecider streamGroupDecider, String str4, String str5, String str6, long j, boolean z2, boolean z3, boolean z4, boolean z5, String str7, boolean z6, boolean z7, boolean z8, String str8, boolean z9, boolean z10);

    @Override // com.facebook.realtime.requeststream.api.BaseRequestStreamClient
    public NativeStream createStream(String str, byte[] bArr, String str2, StreamEventHandler streamEventHandler, Executor executor) {
        return createStreamNative(str, bArr, str2, streamEventHandler, executor, 0, (StreamOptions) this.mStreamOptionsProvider.get());
    }

    public final native boolean writeBugReportToFile(String str);

    @Override // com.facebook.realtime.requeststream.api.BaseRequestStreamClient
    public NativeStream createStream(String str, byte[] bArr, String str2, StreamEventHandler streamEventHandler, Executor executor, int i) {
        StreamOptions streamOptions;
        InterfaceC12750aj interfaceC12750aj = this.mStreamOptionsProvider;
        if (interfaceC12750aj != null) {
            streamOptions = (StreamOptions) interfaceC12750aj.get();
        } else {
            streamOptions = null;
        }
        return createStreamNative(str, bArr, str2, streamEventHandler, executor, i, streamOptions);
    }
}
