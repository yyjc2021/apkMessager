package com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes10.dex */
public class SingleFilterFactory {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mediapipeline-iglufilter-holder");
    }

    public SingleFilterFactory(HybridData hybridData) {
        this.mHybridData = hybridData;
    }
}
