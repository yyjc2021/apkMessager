package com.facebook.java2js;

import p000X.C20050pB;

/* loaded from: classes5.dex */
public class JNISlowPathLoader {
    static {
        C20050pB.loadLibrary("java2js-slow");
    }

    public static native long getSlowPaths();
}
