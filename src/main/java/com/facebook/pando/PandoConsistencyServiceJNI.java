package com.facebook.pando;

import com.facebook.jni.HybridClassBase;
import java.util.List;
import java.util.concurrent.Executor;
import p000X.C20050pB;
import p000X.C85233xz;

/* loaded from: classes2.dex */
public final class PandoConsistencyServiceJNI extends HybridClassBase {
    public static final C85233xz Companion = new C85233xz();

    static {
        C20050pB.loadLibrary("pando-jni");
    }

    public static final native PandoConsistencyServiceJNI create(PandoConsistencyStackJNI pandoConsistencyStackJNI, Executor executor, int i, boolean z, int i2, boolean z2, int i3, boolean z3, boolean z4, boolean z5, int i4);

    public static final native void setOptionalGetterOptimizationEnabled(boolean z);

    public final native void maybeSchedulePrune(boolean z);

    public final native void publishTreeUpdaters(List list, boolean z);

    public final native void setPublishPostProcessor(PandoPublishPostProcessorProvider pandoPublishPostProcessorProvider);

    public final native int subscriptionsCountRacey();
}
