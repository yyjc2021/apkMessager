package com.facebook.rsys.realtimesession.feature.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.C20050pB;
import p000X.C8Ou;
import p000X.C8RY;

/* loaded from: classes5.dex */
public abstract class RealtimeSessionFeatureFactory {

    public final class CProxy extends RealtimeSessionFeatureFactory {
        static {
            if (C8Ou.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (C8RY.A00().A01()) {
                C20050pB.loadLibrary("rsysfeaturerealtimesessionjniStaging");
            } else {
                C20050pB.loadLibrary("rsysfeaturerealtimesessionjniLatest");
            }
            C8Ou.A00 = true;
        }

        public static native FeatureHolder create();

        public static native RealtimeSessionFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
