package com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C52937Pvz;

/* loaded from: classes10.dex */
public final class IgluIODescriptor {
    public static final C52937Pvz Companion = new C52937Pvz();
    public HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mediapipeline-iglufilter-holder");
    }

    public static final native HybridData initHybrid(int i, int i2, int i3, int i4, int i5, int i6);
}
