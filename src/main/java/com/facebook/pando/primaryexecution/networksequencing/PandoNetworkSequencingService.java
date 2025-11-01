package com.facebook.pando.primaryexecution.networksequencing;

import com.facebook.jni.HybridData;
import com.facebook.pando.PandoPrimaryExecution;
import p000X.C20050pB;
import p000X.C47282MfV;

/* loaded from: classes9.dex */
public final class PandoNetworkSequencingService extends PandoPrimaryExecution {
    public static final C47282MfV Companion = new C47282MfV();

    static {
        C20050pB.loadLibrary("pando-client-networksequencing-jni");
    }

    public static final native HybridData initHybridData(PandoPrimaryExecution pandoPrimaryExecution);
}
