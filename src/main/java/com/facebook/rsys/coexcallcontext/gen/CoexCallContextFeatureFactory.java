package com.facebook.rsys.coexcallcontext.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.AbstractC58280T7r;

/* loaded from: classes11.dex */
public abstract class CoexCallContextFeatureFactory {

    public final class CProxy extends CoexCallContextFeatureFactory {
        static {
            AbstractC58280T7r.A00();
        }

        public static native FeatureHolder create(CoexCallContext coexCallContext);

        public static native CoexCallContextFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
