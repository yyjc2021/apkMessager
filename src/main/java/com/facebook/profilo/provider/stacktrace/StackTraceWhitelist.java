package com.facebook.profilo.provider.stacktrace;

import p000X.C20050pB;

/* loaded from: classes.dex */
public class StackTraceWhitelist {
    public static native void nativeAddToWhitelist(int i);

    public static native void nativeRemoveFromWhitelist(int i);

    static {
        C20050pB.loadLibrary("profilo_stacktrace");
    }
}
