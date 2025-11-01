package com.facebook.realtime.requeststream.builder;

import com.facebook.jni.HybridData;
import com.facebook.realtime.common.appstate.AppStateSyncer;
import com.facebook.realtime.common.streamid.RSStreamIdProvider;
import com.facebook.realtime.requeststream.api.BaseRequestStreamClient;
import com.facebook.realtime.requeststream.client.SandboxConfigSource;
import p000X.C20050pB;
import p000X.C203619l6;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public abstract class RequestStreamBuilder {
    public static final C203619l6 Companion = new C203619l6();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("rs-builder-jni");
    }

    public RequestStreamBuilder(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }

    public final BaseRequestStreamClient build() {
        return buildNative();
    }

    public final native RequestStreamClientImpl buildNative();

    public final native RequestStreamBuilder disableAmendmentBuffering();

    public final native RequestStreamBuilder enableE2ELogging(LoggingConfig loggingConfig);

    public final native RequestStreamBuilder enableFlipperPlugin();

    public final native RequestStreamBuilder enableSandboxOverride(SandboxConfigSource sandboxConfigSource);

    public final native RequestStreamBuilder enableThrottling(String str);

    public final native RequestStreamBuilder listenToAppState(AppStateSyncer appStateSyncer);

    public final native RequestStreamBuilder withStreamIdProvider(RSStreamIdProvider rSStreamIdProvider);
}
