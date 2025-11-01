package com.facebook.cameracore.mediapipeline.standalonetracking;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectServiceHost;
import com.facebook.jni.HybridData;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import java.util.List;
import p000X.C21139A9v;
import p000X.QXQ;

/* loaded from: classes10.dex */
public class ARTrackingController {
    public EffectServiceHost mEffectServiceHost;
    public HybridData mHybridData;

    public static native HybridData initHybrid(EffectServiceHost effectServiceHost, ManifestBuilder manifestBuilder, List list, boolean z);

    private native TrackingResult trackNewData(long j);

    public TrackingResult updateAndTrackFrame(C21139A9v c21139A9v, int i, boolean z) {
        QuickPerformanceLoggerProvider.getQPLInstance().markerStart(16318548);
        this.mEffectServiceHost.updateFrame(c21139A9v, i, z);
        TrackingResult trackingResultTrackNewData = trackNewData(((QXQ) c21139A9v.get()).A07);
        QuickPerformanceLoggerProvider.getQPLInstance().markerEnd(16318548, (short) 2);
        return trackingResultTrackNewData;
    }
}
