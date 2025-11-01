package com.facebook.onecamera.components.mediapipeline.p083gl.context.igl;

import p000X.C20050pB;
import p000X.Q6A;

/* loaded from: classes10.dex */
public final class IglContextNativeCreator {
    public static final Q6A Companion = new Q6A();

    static {
        C20050pB.loadLibrary("mediapipeline-igl-context");
    }

    public native IglContext create();
}
