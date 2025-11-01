package com.facebook.rsys.view.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.base.gen.FeatureHolder;
import p000X.C8O4;

/* loaded from: classes5.dex */
public abstract class ViewFeatureFactory {

    public final class CProxy extends ViewFeatureFactory {
        static {
            C8O4.A00();
        }

        public static native FeatureHolder create(ViewProxy viewProxy);

        public static native ViewFeatureFactory createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
