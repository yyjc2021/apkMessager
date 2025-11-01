package com.facebook.rsys.callinfo.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.C8O8;

/* loaded from: classes5.dex */
public abstract class CallInfoFeatureFactory {

    public final class CProxy extends CallInfoFeatureFactory {
        static {
            C8O8.A00();
        }

        public static native FeatureHolder create(CallInfoStore callInfoStore);

        public static native CallInfoFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
