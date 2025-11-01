package com.facebook.cdl.gltfmemorypointerholder;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C52968PwU;

/* loaded from: classes10.dex */
public final class LiveEditingRawMemoryPointerHolder {
    public static final C52968PwU Companion = new C52968PwU();
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("gltfholdernew");
    }

    private final native HybridData initHybrid();
}
