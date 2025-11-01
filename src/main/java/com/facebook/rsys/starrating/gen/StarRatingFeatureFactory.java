package com.facebook.rsys.starrating.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.AbstractC176828Oq;

/* loaded from: classes5.dex */
public abstract class StarRatingFeatureFactory {

    public final class CProxy extends StarRatingFeatureFactory {
        static {
            AbstractC176828Oq.A00();
        }

        public static native FeatureHolder create(StarRatingProxy starRatingProxy, int i);

        public static native StarRatingFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
