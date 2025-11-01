package com.facebook.reliability.ulimit;

import p000X.AbstractC19000nL;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class Ulimit {
    public static final boolean sNativeLibLoaded;

    static {
        boolean z = true;
        try {
            C20050pB.loadLibrary("reliability");
        } catch (UnsatisfiedLinkError e) {
            AbstractC19000nL.A04("Ulimit", "Failed to load reliability native library", e);
            z = false;
        }
        sNativeLibLoaded = z;
    }

    public static native void setNativeMaxUlimit();
}
