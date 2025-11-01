package com.facebook.onecamera.components.mediapipeline.p083gl.context.igl;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.insights.GPUInsights;
import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.Q69;

/* loaded from: classes10.dex */
public final class IglContext {
    public static final Q69 Companion = new Q69();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mediapipeline-igl-context");
    }

    public IglContext(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public final native void attachInsightsNative(GPUInsights gPUInsights);

    public final native void detachInsightsNative(GPUInsights gPUInsights);

    public final native void finish();

    public final native void flush();

    public final native void release();
}
