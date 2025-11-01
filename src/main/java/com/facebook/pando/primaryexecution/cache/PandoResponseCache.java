package com.facebook.pando.primaryexecution.cache;

import com.facebook.jni.HybridData;
import com.facebook.stash.core.FileStash;
import java.util.concurrent.Executor;
import p000X.C18P;
import p000X.C20050pB;
import p000X.C47279MfS;

/* loaded from: classes9.dex */
public final class PandoResponseCache {
    public static final C47279MfS Companion = new C47279MfS();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("pando-client-cache-jni");
    }

    public PandoResponseCache(Executor executor, FileStash fileStash) {
        C18P.A1I(executor, fileStash);
        this.mHybridData = initHybridData(executor, fileStash);
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public static final native HybridData initHybridData(Executor executor, FileStash fileStash);
}
