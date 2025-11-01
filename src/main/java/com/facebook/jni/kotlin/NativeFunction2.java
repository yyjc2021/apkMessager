package com.facebook.jni.kotlin;

import com.facebook.jni.HybridData;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC23870wL;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class NativeFunction2 extends AbstractC23870wL implements Function2 {
    public final HybridData mHybridData;

    public NativeFunction2(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }

    @Override // kotlin.jvm.functions.Function2
    public native Object invoke(Object obj, Object obj2);
}
