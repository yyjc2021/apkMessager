package com.facebook.rsys.videoinput.feature.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.AbstractC165647oU;
import p000X.AbstractC198939ae;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public abstract class VideoInputFeatureFactory {

    public final class CProxy extends VideoInputFeatureFactory {
        static {
            if (AbstractC198939ae.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (AbstractC165647oU.A1L()) {
                C20050pB.loadLibrary("rsysfeaturevideoinputjniStaging");
            } else {
                C20050pB.loadLibrary("rsysfeaturevideoinputjniLatest");
            }
            AbstractC198939ae.A00 = true;
        }

        public static native FeatureHolder create();

        public static native VideoInputFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
