package com.facebook.rsys.dcc.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.C20050pB;
import p000X.C8OS;
import p000X.C8RY;

/* loaded from: classes5.dex */
public abstract class DccFeatureFactory {

    public final class CProxy extends DccFeatureFactory {
        static {
            if (C8OS.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (C8RY.A00().A01()) {
                C20050pB.loadLibrary("rsysdccjniStaging");
            } else {
                C20050pB.loadLibrary("rsysdccjniLatest");
            }
            C8OS.A00 = true;
        }

        public static native FeatureHolder create();

        public static native DccFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
