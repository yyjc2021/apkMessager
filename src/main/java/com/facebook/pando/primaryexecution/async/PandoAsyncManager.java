package com.facebook.pando.primaryexecution.async;

import com.facebook.jni.HybridClassBase;
import p000X.C20050pB;
import p000X.C85153xf;

/* loaded from: classes3.dex */
public final class PandoAsyncManager extends HybridClassBase {
    public static final C85153xf Companion = new C85153xf();

    static {
        C20050pB.loadLibrary("pando-client-async-jni");
    }

    public PandoAsyncManager() {
        initHybrid();
    }

    private final native void initHybrid();
}
