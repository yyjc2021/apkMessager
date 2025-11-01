package com.facebook.models;

import com.facebook.jni.HybridData;
import java.util.List;
import p000X.C20050pB;
import p000X.C47249Mew;

/* loaded from: classes9.dex */
public abstract class EvaluatorManager {
    public static final C47249Mew Companion = new C47249Mew();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("models-evaluator");
    }

    public static final native HybridData initHybrid(ModelLoader modelLoader, List list);
}
