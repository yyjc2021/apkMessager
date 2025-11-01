package com.facebook.pando.primaryexecution.cache;

import com.facebook.jni.HybridData;
import com.facebook.pando.PandoPrimaryExecution;
import p000X.C20050pB;
import p000X.C47277MfQ;

/* loaded from: classes9.dex */
public final class PandoCacheService extends PandoPrimaryExecution {
    public static final C47277MfQ Companion = new C47277MfQ();

    static {
        C20050pB.loadLibrary("pando-client-cache-jni");
    }

    public static final native HybridData initHybridData(PandoPrimaryExecution pandoPrimaryExecution, PandoResponseCache pandoResponseCache);
}
