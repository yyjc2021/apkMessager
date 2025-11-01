package com.facebook.proxygen;

import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.HashMap;
import p000X.C0DX;

/* loaded from: classes2.dex */
public class NetworkStatusMonitor extends NativeHandleImpl {
    public BandwidthEstimate mBandwidthEstimate;
    public NetworkStatus mCacheStatus;
    public final EventBase mEventBase;
    public boolean mInitialized;
    public ProxygenRadioMeter mRadioMeter;
    public int mMaxPriority = 7;
    public int mBandwidthSplitSize = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
    public int mCacheDurationInSeconds = 2;
    public int mPoorRtt = 1500;
    public int mModerateRtt = MapboxConstants.ANIMATION_DURATION_SHORT;
    public int mGoodRtt = 50;
    public int mPoorUL = HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS;
    public int mModerateUL = 110000;
    public int mGoodUL = 400000;
    public int mPoorDL = 150000;
    public int mModerateDL = 550000;
    public int mGoodDL = 2000000;
    public boolean mCalcBandwidthOnEvbThreadEnabled = true;

    public NetworkStatusMonitor(EventBase eventBase) {
        this.mEventBase = eventBase;
    }

    private native BandwidthEstimate getBandwidthEstimateNative();

    private native void getNetworkStatusNative();

    public native void close();

    public void finalize() {
        int iA03 = C0DX.A03(-634317542);
        try {
            close();
            C0DX.A09(606668137, iA03);
        } catch (Throwable th) {
            C0DX.A09(1406549435, iA03);
            throw th;
        }
    }

    public native HashMap getAccumulativeRadioCounterData();

    public BandwidthEstimate getBandwidthEstimate() {
        if (!this.mInitialized) {
            return null;
        }
        BandwidthEstimate bandwidthEstimateNative = getBandwidthEstimateNative();
        this.mBandwidthEstimate = bandwidthEstimateNative;
        return bandwidthEstimateNative;
    }

    public long getConnectionLevelTraceDuration() {
        return getConnectionLevelTraceDurationNative();
    }

    public native long getConnectionLevelTraceDurationNative();

    public SocketData[] getInboundConnectionLevelTraceData() {
        return getInboundConnectionLevelTraceDataNative();
    }

    public native SocketData[] getInboundConnectionLevelTraceDataNative();

    public NetworkStatus getNetworkStatus() {
        if (!this.mInitialized) {
            return null;
        }
        getNetworkStatusNative();
        return this.mCacheStatus;
    }

    public SocketData[] getOutboundConnectionLevelTraceData() {
        return getOutboundConnectionLevelTraceDataNative();
    }

    public native SocketData[] getOutboundConnectionLevelTraceDataNative();

    public native HashMap getRadioData();

    public void init(int i) {
        init(this.mEventBase, this.mRadioMeter, i, this.mMaxPriority, this.mBandwidthSplitSize, this.mCacheDurationInSeconds, this.mPoorRtt, this.mModerateRtt, this.mGoodRtt, this.mPoorUL, this.mModerateUL, this.mGoodUL, this.mPoorDL, this.mModerateDL, this.mGoodDL, this.mCalcBandwidthOnEvbThreadEnabled);
        this.mInitialized = true;
    }

    public native void init(EventBase eventBase, ProxygenRadioMeter proxygenRadioMeter, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, boolean z);

    public void setCacheDuration(int i) {
        this.mCacheDurationInSeconds = i;
    }

    public void setCalcBandwidthOnEvbThreadEnabled(boolean z) {
        this.mCalcBandwidthOnEvbThreadEnabled = z;
    }

    public native void setNetworkType(int i, int i2);

    public void setRadioMeter(ProxygenRadioMeter proxygenRadioMeter) {
        this.mRadioMeter = proxygenRadioMeter;
    }

    public long startConnectionLevelTracing(String str) {
        return startConnectionLevelTracingNative(str);
    }

    public native long startConnectionLevelTracingNative(String str);

    public void stopConnectionLevelTracing() {
        stopConnectionLevelTracingNative();
    }

    public native void stopConnectionLevelTracingNative();
}
