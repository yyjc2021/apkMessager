package com.facebook.rsys.videoscore.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.AbstractC165647oU;
import p000X.AbstractC198949af;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public abstract class VideoScoreFeatureFactory {

    public final class CProxy extends VideoScoreFeatureFactory {
        static {
            if (AbstractC198949af.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (AbstractC165647oU.A1L()) {
                C20050pB.loadLibrary("rsysvideoscorejniStaging");
            } else {
                C20050pB.loadLibrary("rsysvideoscorejniLatest");
            }
            AbstractC198949af.A00 = true;
        }

        public static native FeatureHolder create(VideoScoreProxy videoScoreProxy);

        public static native VideoScoreFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
