package com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C52936Pvy;

/* loaded from: classes10.dex */
public abstract class IgluExternalRenderDelegateHolder {
    public static final C52936Pvy Companion = new C52936Pvy();
    public HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mediapipeline-iglufilter-holder");
    }

    public static final native HybridData initHybrid(FilterWeakPtr filterWeakPtr, IgluExternalRenderDelegateWrapper igluExternalRenderDelegateWrapper);

    private final native void releaseNative();

    public abstract void release();
}
