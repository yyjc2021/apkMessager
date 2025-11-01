package com.facebook.privacy.zone.upf.nocton;

import com.facebook.jni.HybridData;
import java.util.Map;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C47340MgT;

/* loaded from: classes9.dex */
public final class AndroidPurposePolicyFlowsToEvaluator {
    public static final C47340MgT Companion = new C47340MgT();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mobile_purpose_policy");
    }

    public AndroidPurposePolicyFlowsToEvaluator(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }

    public static final native int flowsTo(String str, String str2, Map map);

    public static final native HybridData initHybrid0();

    public AndroidPurposePolicyFlowsToEvaluator() {
        this(initHybrid0());
    }
}
