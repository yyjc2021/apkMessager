package com.facebook.rsys.grid.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.C8No;

/* loaded from: classes5.dex */
public abstract class GridFeatureFactory {

    public final class CProxy extends GridFeatureFactory {
        static {
            C8No.A00();
        }

        public static native FeatureHolder create(GridProxy gridProxy, GridOrderingParameters gridOrderingParameters);

        public static native GridFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
