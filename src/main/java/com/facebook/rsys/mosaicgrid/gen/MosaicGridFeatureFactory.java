package com.facebook.rsys.mosaicgrid.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.AbstractC189778wl;

/* loaded from: classes5.dex */
public abstract class MosaicGridFeatureFactory {

    public final class CProxy extends MosaicGridFeatureFactory {
        static {
            AbstractC189778wl.A00();
        }

        public static native FeatureHolder create(MosaicGridProxy mosaicGridProxy, MosaicGridParams mosaicGridParams);

        public static native MosaicGridFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
