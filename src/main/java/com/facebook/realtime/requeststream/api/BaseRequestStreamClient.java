package com.facebook.realtime.requeststream.api;

import com.facebook.jni.HybridData;
import com.facebook.realtime.requeststream.streameventhandler.StreamEventHandler;
import com.facebook.realtime.requeststream.streamref.NativeStream;
import java.util.concurrent.Executor;
import p000X.AbstractC93764aE;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C5FB;

/* loaded from: classes9.dex */
public abstract class BaseRequestStreamClient {
    public static final C5FB Companion = new C5FB();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("rs-api-jni");
    }

    public BaseRequestStreamClient(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }

    public NativeStream createStream(String str, byte[] bArr, String str2, StreamEventHandler streamEventHandler, Executor executor) {
        AbstractC93764aE.A0k(0, str, streamEventHandler, executor);
        return createStreamNative(str, bArr, str2, streamEventHandler, executor, 0, null);
    }

    public final native NativeStream createStreamNative(String str, byte[] bArr, String str2, StreamEventHandler streamEventHandler, Executor executor, int i, StreamOptions streamOptions);

    public native void onClientSessionEnded();

    public NativeStream createStream(String str, byte[] bArr, String str2, StreamEventHandler streamEventHandler, Executor executor, int i, StreamOptions streamOptions) {
        AbstractC93764aE.A0k(0, str, streamEventHandler, executor);
        C24750yX.A0G(streamOptions, 6);
        return createStreamNative(str, bArr, str2, streamEventHandler, executor, i, streamOptions);
    }

    public NativeStream createStream(String str, byte[] bArr, String str2, StreamEventHandler streamEventHandler, Executor executor, int i) {
        AbstractC93764aE.A0k(0, str, streamEventHandler, executor);
        return createStreamNative(str, bArr, str2, streamEventHandler, executor, i, null);
    }
}
