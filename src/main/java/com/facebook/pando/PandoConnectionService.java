package com.facebook.pando;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C47271MfK;

/* loaded from: classes9.dex */
public final class PandoConnectionService extends PandoPrimaryExecution {
    public static final C47271MfK Companion = new C47271MfK();

    static {
        C20050pB.loadLibrary("pando-connection-jni");
    }

    public static final native HybridData initHybridData(PandoPrimaryExecution pandoPrimaryExecution, ConnectionManager connectionManager, boolean z);
}
