package com.facebook.rsys.dtmf.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.C8P6;

/* loaded from: classes5.dex */
public abstract class DtmfFeatureFactory {

    public final class CProxy extends DtmfFeatureFactory {
        static {
            C8P6.A00();
        }

        public static native FeatureHolder create();

        public static native DtmfFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
