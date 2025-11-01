package com.facebook.rsys.cowatchad.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.AbstractC58282T7t;

/* loaded from: classes11.dex */
public abstract class CowatchAdFeatureFactory {

    public final class CProxy extends CowatchAdFeatureFactory {
        static {
            AbstractC58282T7t.A00();
        }

        public static native FeatureHolder create(CowatchAdPlayerProxy cowatchAdPlayerProxy, CowatchAdMediaPlayerProxy cowatchAdMediaPlayerProxy, CowatchAdStore cowatchAdStore);

        public static native CowatchAdFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
