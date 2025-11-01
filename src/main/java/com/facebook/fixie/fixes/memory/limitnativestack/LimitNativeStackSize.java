package com.facebook.fixie.fixes.memory.limitnativestack;

import p000X.C20050pB;

/* loaded from: classes3.dex */
public class LimitNativeStackSize {
    static {
        C20050pB.loadLibrary("limitstack");
    }

    public static native void limitNativeStackSize(int i);
}
