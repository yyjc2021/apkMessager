package com.facebook.pando.primaryexecution.cache;

import com.facebook.jni.HybridData;
import com.facebook.pando.PandoPrimaryExecution;
import java.util.concurrent.ScheduledExecutorService;
import p000X.C18Q;
import p000X.C20050pB;
import p000X.C47278MfR;

/* loaded from: classes9.dex */
public final class PandoCacheTimeoutService extends PandoPrimaryExecution {
    public static final C47278MfR Companion = new C47278MfR();

    static {
        C20050pB.loadLibrary("pando-client-cache-jni");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PandoCacheTimeoutService(PandoPrimaryExecution pandoPrimaryExecution, PandoResponseCache pandoResponseCache, ScheduledExecutorService scheduledExecutorService) {
        super(initHybridData(pandoPrimaryExecution, pandoResponseCache, scheduledExecutorService));
        C18Q.A0W(pandoPrimaryExecution, pandoResponseCache, scheduledExecutorService);
    }

    public static final native HybridData initHybridData(PandoPrimaryExecution pandoPrimaryExecution, PandoResponseCache pandoResponseCache, ScheduledExecutorService scheduledExecutorService);
}
