package com.facebook.onecamera.components.mediapipeline.p083gl.context.igl;

import com.facebook.jni.HybridData;
import java.util.Map;
import p000X.C20050pB;
import p000X.Q6C;

/* loaded from: classes10.dex */
public final class IglTexture {
    public static final Q6C Companion = new Q6C();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mediapipeline-igl-context");
    }

    public IglTexture(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public final native int getHandle();

    public final native int getHeight();

    public final native Map getParams();

    public final native int getTarget();

    public final native int getWidth();

    public final native void release();
}
