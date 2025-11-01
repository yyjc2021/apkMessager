package com.facebook.tigon.requestprioritization.messenger;

import com.facebook.jni.HybridData;
import com.facebook.tigon.requestprioritization.calculatorprovider.HttpPriorityCalculatorProvider;
import p000X.C20050pB;
import p000X.C58872ks;

/* loaded from: classes2.dex */
public final class M4AHttpPriorityCalculatorProvider extends HttpPriorityCalculatorProvider {
    public static final C58872ks Companion = new C58872ks();

    static {
        C20050pB.loadLibrary("m4acalculatorprovider");
    }

    public M4AHttpPriorityCalculatorProvider() {
        this.mHybridData = initHybrid();
    }

    public static final native HybridData initHybrid();
}
