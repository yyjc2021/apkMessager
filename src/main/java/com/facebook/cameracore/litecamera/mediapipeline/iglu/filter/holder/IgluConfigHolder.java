package com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.insights.GPUInsights;
import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes10.dex */
public class IgluConfigHolder {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mediapipeline-iglufilter-holder");
    }

    public IgluConfigHolder(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    private native void attachInsightsNative(GPUInsights gPUInsights);

    private native void detachInsightsNative(GPUInsights gPUInsights);

    private native void releaseNative();

    public void release() {
        releaseNative();
    }
}
