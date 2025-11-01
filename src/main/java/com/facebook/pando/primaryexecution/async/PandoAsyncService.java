package com.facebook.pando.primaryexecution.async;

import com.facebook.jni.HybridData;
import com.facebook.pando.PandoPrimaryExecution;
import p000X.C18P;
import p000X.C20050pB;
import p000X.C4TV;

/* loaded from: classes3.dex */
public final class PandoAsyncService extends PandoPrimaryExecution {
    public static final C4TV Companion = new C4TV();

    static {
        C20050pB.loadLibrary("pando-client-async-jni");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PandoAsyncService(PandoPrimaryExecution pandoPrimaryExecution, PandoAsyncManager pandoAsyncManager) {
        super(initHybridData(pandoPrimaryExecution, pandoAsyncManager));
        C18P.A1I(pandoPrimaryExecution, pandoAsyncManager);
    }

    public static final native HybridData initHybridData(PandoPrimaryExecution pandoPrimaryExecution, PandoAsyncManager pandoAsyncManager);
}
