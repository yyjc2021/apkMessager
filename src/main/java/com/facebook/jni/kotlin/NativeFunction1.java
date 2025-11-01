package com.facebook.jni.kotlin;

import com.facebook.jni.HybridData;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC23870wL;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class NativeFunction1 extends AbstractC23870wL implements Function1 {
    public final HybridData mHybridData;

    public NativeFunction1(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }

    @Override // kotlin.jvm.functions.Function1
    public native Object invoke(Object obj);
}
