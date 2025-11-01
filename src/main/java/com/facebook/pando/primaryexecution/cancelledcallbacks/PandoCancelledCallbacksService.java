package com.facebook.pando.primaryexecution.cancelledcallbacks;

import com.facebook.jni.HybridData;
import com.facebook.pando.PandoPrimaryExecution;
import p000X.C20050pB;
import p000X.C47280MfT;

/* loaded from: classes9.dex */
public final class PandoCancelledCallbacksService extends PandoPrimaryExecution {
    public static final C47280MfT Companion = new C47280MfT();

    static {
        C20050pB.loadLibrary("pando-client-cancelledcallbacks-jni");
    }

    public static final native HybridData initHybridData(PandoPrimaryExecution pandoPrimaryExecution);
}
