package com.facebook.rsys.livewith.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.AbstractC58285T7w;

/* loaded from: classes11.dex */
public abstract class LiveWithFeatureFactory {

    public final class CProxy extends LiveWithFeatureFactory {
        static {
            AbstractC58285T7w.A00();
        }

        public static native FeatureHolder create(LiveWithProxy liveWithProxy);

        public static native LiveWithFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
