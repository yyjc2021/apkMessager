package com.facebook.rsys.polls.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.AbstractC204679nV;

/* loaded from: classes5.dex */
public abstract class PollsFeatureFactory {

    public final class CProxy extends PollsFeatureFactory {
        static {
            AbstractC204679nV.A00();
        }

        public static native FeatureHolder create(PollsProxy pollsProxy);

        public static native PollsFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
