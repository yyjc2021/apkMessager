package com.facebook.cdl.gltfmemorypointerholder;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C52967PwT;

/* loaded from: classes10.dex */
public final class GltfMemoryPointerWrapper {
    public static final C52967PwT Companion = new C52967PwT();
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("gltfholdernew");
    }

    private final native HybridData initHybrid();

    public final native boolean hasColorizationData();
}
