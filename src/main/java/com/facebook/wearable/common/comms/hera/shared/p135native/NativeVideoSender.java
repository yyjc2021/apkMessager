package com.facebook.wearable.common.comms.hera.shared.p135native;

import com.facebook.jni.HybridData;
import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource;
import com.facebook.wearable.common.comms.rtc.hera.intf.IVideoSender;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class NativeVideoSender implements IVideoSender {
    public boolean enableBwe;
    public boolean enableResScaling;
    public C03R[] lowBandwidthThresholdKbpsAndWarningIntervalMs;
    public final HybridData mHybridData;
    public Function2 onLowBandwidthThresholdCrossedCallback;
    public final int streamId;

    public NativeVideoSender(int i, IRawVideoSource iRawVideoSource) {
        C24750yX.A0G(iRawVideoSource, 2);
        this.streamId = i;
        HeraNativeLoader.load();
        this.mHybridData = initHybrid(this.streamId, iRawVideoSource);
        this.enableBwe = true;
    }

    private final native void activateNative(boolean z, boolean z2, boolean z3, int[] iArr);

    private final native void deactivateNative();

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid(int i, IRawVideoSource iRawVideoSource);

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

    @Override // p000X.InterfaceC55921RsP
    public void activate() {
        boolean z = this.enableBwe;
        boolean z2 = this.enableResScaling;
        boolean zA1S = AnonymousClass001.A1S(this.onLowBandwidthThresholdCrossedCallback);
        C03R[] c03rArr = this.lowBandwidthThresholdKbpsAndWarningIntervalMs;
        activateNative(z, z2, zA1S, c03rArr != null ? UtilsKt.flatMapArray(c03rArr) : new int[0]);
    }

    @Override // p000X.InterfaceC55921RsP
    public void deactivate() {
        deactivateNative();
    }

    @Override // p000X.InterfaceC55921RsP
    public native String getDebugStats();

    public boolean getEnableBwe() {
        return this.enableBwe;
    }

    public boolean getEnableResScaling() {
        return this.enableResScaling;
    }

    public C03R[] getLowBandwidthThresholdKbpsAndWarningIntervalMs() {
        return this.lowBandwidthThresholdKbpsAndWarningIntervalMs;
    }

    public Function2 getOnLowBandwidthThresholdCrossedCallback() {
        return this.onLowBandwidthThresholdCrossedCallback;
    }

    @Override // p000X.InterfaceC55921RsP
    public int getStreamId() {
        return this.streamId;
    }

    public void setEnableBwe(boolean z) {
        this.enableBwe = z;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IVideoSender
    public void setEnableResScaling(boolean z) {
        this.enableResScaling = z;
    }

    public void setLowBandwidthThresholdKbpsAndWarningIntervalMs(C03R[] c03rArr) {
        this.lowBandwidthThresholdKbpsAndWarningIntervalMs = c03rArr;
    }

    public void setOnLowBandwidthThresholdCrossedCallback(Function2 function2) {
        this.onLowBandwidthThresholdCrossedCallback = function2;
    }
}
