package com.facebook.rsys.netobject.feature.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.C20050pB;
import p000X.C8Ow;
import p000X.C8RY;

/* loaded from: classes5.dex */
public abstract class NetObjectFeatureFactory {

    public final class CProxy extends NetObjectFeatureFactory {
        static {
            if (C8Ow.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (C8RY.A00().A01()) {
                C20050pB.loadLibrary("rsysfeaturenetobjectjniStaging");
            } else {
                C20050pB.loadLibrary("rsysfeaturenetobjectjniLatest");
            }
            C8Ow.A00 = true;
        }

        public static native FeatureHolder create();

        public static native NetObjectFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
