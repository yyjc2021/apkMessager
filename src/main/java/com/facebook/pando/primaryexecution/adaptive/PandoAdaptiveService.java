package com.facebook.pando.primaryexecution.adaptive;

import com.facebook.jni.HybridData;
import com.facebook.pando.PandoPrimaryExecution;
import p000X.C20050pB;
import p000X.C47275MfO;

/* loaded from: classes9.dex */
public final class PandoAdaptiveService extends PandoPrimaryExecution {
    public static final C47275MfO Companion = new C47275MfO();

    static {
        C20050pB.loadLibrary("pando-client-adaptive-jni");
    }

    public static final native HybridData initHybridData(PandoPrimaryExecution pandoPrimaryExecution);
}
