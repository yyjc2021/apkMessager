package com.facebook.multifeed.ranking.core.value_model;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes3.dex */
public class ClientValueModelHolder {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("value_model_holder-jni");
    }

    public ClientValueModelHolder(String str, String str2) {
        this.mHybridData = initHybrid(str, "default");
    }

    private native String[] getClientFeaturesNative();

    private native String[] getRequiredEventsNative();

    private native String[] getRequiredFeaturesNative();

    public static native HybridData initHybrid(String str, String str2);

    private native double scoreNative(double[] dArr, double[] dArr2);

    private native double scoreNativeWithServerFeatures(double[] dArr, double[] dArr2, String str);

    private native double scoreNativeWithServerFeaturesDebug(double[] dArr, double[] dArr2, String str, String[] strArr);

    public String[] getRequiredEvents() {
        return getRequiredEventsNative();
    }

    public String[] getRequiredFeatures() {
        return getRequiredFeaturesNative();
    }

    public double score(double[] dArr, double[] dArr2) {
        return scoreNative(dArr, dArr2);
    }
}
