package com.facebook.tigon.javaservice;

import com.facebook.jni.HybridData;
import p000X.C0RU;

/* loaded from: classes9.dex */
public abstract class AbstractRequestToken {
    public final HybridData mHybridData;

    public AbstractRequestToken(HybridData hybridData) {
        throw C0RU.createAndThrow();
    }

    public abstract void cancel();

    public abstract void changeHttpPriority(byte b, boolean z);
}
