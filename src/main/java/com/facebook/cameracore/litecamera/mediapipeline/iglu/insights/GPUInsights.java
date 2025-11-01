package com.facebook.cameracore.litecamera.mediapipeline.iglu.insights;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C52941Pw3;
import p000X.InterfaceC55531Rjw;

/* loaded from: classes10.dex */
public final class GPUInsights {
    public static final C52941Pw3 Companion = new C52941Pw3();
    public InterfaceC55531Rjw gpuEventLogger;
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("mediapipeline-iglufilter-insights");
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public static final native HybridData initHybrid();

    public final native void clearGPUError();

    public final native int getAllocatedTextureBytes();

    public final native int getAllocatedTextureCount();

    public final native String getGPUError();

    public final void logExistingEvents(String str) {
        getGPUError();
    }

    public final native String makeAndHoldATexture(int i, boolean z);

    public final void setGpuLogger(InterfaceC55531Rjw interfaceC55531Rjw) {
        this.gpuEventLogger = interfaceC55531Rjw;
    }

    public final native void triggerGPUError(int i);
}
