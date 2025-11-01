package com.facebook.rsys.appstate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.AbstractC176738Nb;

/* loaded from: classes5.dex */
public abstract class AppstateFeatureFactory {

    public final class CProxy extends AppstateFeatureFactory {
        static {
            AbstractC176738Nb.A00();
        }

        public static native FeatureHolder create();

        public static native AppstateFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
