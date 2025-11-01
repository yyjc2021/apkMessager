package com.facebook.models.factories;

import com.facebook.jni.HybridData;
import com.facebook.models.AbstractEvaluatorFactory;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class GbdtEvaluatorFactory extends AbstractEvaluatorFactory {
    static {
        C20050pB.loadLibrary("models-gbdt");
    }

    public GbdtEvaluatorFactory() {
        super(initHybrid());
    }

    public static native HybridData initHybrid();
}
