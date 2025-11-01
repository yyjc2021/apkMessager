package com.facebook.wearable.common.comms.hera.shared.p135native;

import com.facebook.jni.HybridData;
import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import com.facebook.wearable.common.comms.rtc.hera.intf.ISurfaceVideoSink;
import com.facebook.wearable.common.comms.rtc.hera.intf.IVideoReceiver;
import com.meta.wearable.warp.core.intf.common.IManagedBufferPool;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C18P;
import p000X.InterfaceC55553RkM;
import p000X.InterfaceC56182RxN;

/* loaded from: classes10.dex */
public final class NativeVideoReceiver implements IVideoReceiver {
    public final InterfaceC56182RxN encodedFrameCallback;
    public Function0 frameListener;
    public C03R[] lowBandwidthThresholdKbpsAndWarningIntervalMs;
    public final HybridData mHybridData;
    public Function2 onLowBandwidthThresholdCrossedCallback;
    public InterfaceC55553RkM onStreamEnded;
    public final boolean sgVideoDecoderEnableAsync;
    public final boolean sgVideoDecoderEnableLowLatency;
    public final int streamId;
    public final boolean useSgVideoDecoder;

    public NativeVideoReceiver(int i, ISurfaceVideoSink iSurfaceVideoSink, InterfaceC56182RxN interfaceC56182RxN, int i2, boolean z, boolean z2, boolean z3, Function0 function0) {
        this.streamId = i;
        this.encodedFrameCallback = interfaceC56182RxN;
        this.useSgVideoDecoder = z;
        this.sgVideoDecoderEnableAsync = z2;
        this.sgVideoDecoderEnableLowLatency = z3;
        HeraNativeLoader.load();
        if (iSurfaceVideoSink == null && interfaceC56182RxN == null && i2 == -1) {
            throw AnonymousClass001.A0L("At least one of rawVideoSink, encodedFrameListener or outputFileDescriptor must be non-null/not -1.");
        }
        this.mHybridData = initHybrid(this.streamId, iSurfaceVideoSink, AnonymousClass001.A1S(interfaceC56182RxN), i2);
        this.frameListener = function0;
    }

    private final native void connectNative(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, boolean z3, boolean z4, int[] iArr);

    private final native void disconnectNative();

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid(int i, ISurfaceVideoSink iSurfaceVideoSink, boolean z, int i2);

    private final void onEncodedFrame(IManagedBufferPool.IManagedBuffer iManagedBuffer, int i, int i2, long j) {
        try {
            InterfaceC56182RxN interfaceC56182RxN = this.encodedFrameCallback;
            if (interfaceC56182RxN != null) {
                interfaceC56182RxN.onEncodedVideoFrame(iManagedBuffer, i, i2, j);
            }
        } catch (Throwable th) {
            UtilsKt.handleUncaughtException(th);
        }
    }

    private final void onFrameRendered() {
        try {
            Function0 function0 = this.frameListener;
            if (function0 != null) {
                function0.invoke();
            }
        } catch (Throwable th) {
            UtilsKt.handleUncaughtException(th);
        }
    }

    private final void onLowBandwidthThresholdCrossed(int i, boolean z) {
        try {
            Function2 function2 = this.onLowBandwidthThresholdCrossedCallback;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(i), Boolean.valueOf(z));
            }
        } catch (Throwable th) {
            UtilsKt.handleUncaughtException(th);
        }
    }

    private final void onStreamEnded() {
    }

    private final native void requestStopNative();

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IVideoReceiver
    public void connect(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8) {
        int iA03 = C18P.A03(num);
        int iA032 = C18P.A03(num2);
        int iA033 = C18P.A03(num3);
        int iA034 = C18P.A03(num4);
        int iA035 = C18P.A03(num5);
        int iA036 = C18P.A03(num6);
        int iA037 = C18P.A03(num7);
        int iA038 = C18P.A03(num8);
        boolean z = this.useSgVideoDecoder;
        boolean z2 = this.sgVideoDecoderEnableAsync;
        boolean z3 = this.sgVideoDecoderEnableLowLatency;
        boolean zA1S = AnonymousClass001.A1S(this.onLowBandwidthThresholdCrossedCallback);
        C03R[] c03rArr = this.lowBandwidthThresholdKbpsAndWarningIntervalMs;
        connectNative(iA03, iA032, iA033, iA034, iA035, iA036, iA037, iA038, z, z2, z3, zA1S, c03rArr != null ? UtilsKt.flatMapArray(c03rArr) : new int[0]);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IVideoReceiver
    public void disconnect() {
        disconnectNative();
    }

    @Override // p000X.InterfaceC55830RqS
    public native String getDebugStats();

    public Function0 getFrameListener() {
        return this.frameListener;
    }

    public C03R[] getLowBandwidthThresholdKbpsAndWarningIntervalMs() {
        return this.lowBandwidthThresholdKbpsAndWarningIntervalMs;
    }

    public Function2 getOnLowBandwidthThresholdCrossedCallback() {
        return this.onLowBandwidthThresholdCrossedCallback;
    }

    public InterfaceC55553RkM getOnStreamEnded() {
        return null;
    }

    @Override // p000X.InterfaceC55830RqS
    public int getStreamId() {
        return this.streamId;
    }

    public void requestStop() {
        requestStopNative();
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IVideoReceiver
    public void setFrameListener(Function0 function0) {
        this.frameListener = function0;
    }

    public void setLowBandwidthThresholdKbpsAndWarningIntervalMs(C03R[] c03rArr) {
        this.lowBandwidthThresholdKbpsAndWarningIntervalMs = c03rArr;
    }

    public void setOnLowBandwidthThresholdCrossedCallback(Function2 function2) {
        this.onLowBandwidthThresholdCrossedCallback = function2;
    }

    public void setOnStreamEnded(InterfaceC55553RkM interfaceC55553RkM) {
        this.onStreamEnded = interfaceC55553RkM;
    }

    public /* synthetic */ NativeVideoReceiver(int i, ISurfaceVideoSink iSurfaceVideoSink, InterfaceC56182RxN interfaceC56182RxN, int i2, boolean z, boolean z2, boolean z3, Function0 function0, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, iSurfaceVideoSink, interfaceC56182RxN, i2, (i3 & 16) != 0 ? false : z, (i3 & 32) != 0 ? false : z2, (i3 & 64) != 0 ? false : z3, (i3 & 128) != 0 ? null : function0);
    }
}
