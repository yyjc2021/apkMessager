package com.facebook.papaya.client.model_loader;

import com.facebook.jni.HybridData;
import p000X.C0RU;
import p000X.C20050pB;
import p000X.C47290Mfd;

/* loaded from: classes9.dex */
public abstract class IModelLoader {
    public static final C47290Mfd Companion = new C47290Mfd();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("papaya-model_loader");
    }

    public IModelLoader(HybridData hybridData) {
        throw C0RU.createAndThrow();
    }
}
