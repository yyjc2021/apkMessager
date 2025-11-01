package com.facebook.pando;

import java.util.concurrent.Executor;
import p000X.C20050pB;
import p000X.C85213xp;

/* loaded from: classes3.dex */
public final class PandoFlipperUtil {
    public static final C85213xp Companion = new C85213xp();

    static {
        C20050pB.loadLibrary("pando-flipper-jni");
    }

    public static final native PandoConsistencyStackJNI createConsistencyStack(PandoConsistencyStackJNI pandoConsistencyStackJNI, Executor executor);
}
