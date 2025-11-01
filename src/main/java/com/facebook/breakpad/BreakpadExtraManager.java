package com.facebook.breakpad;

import p000X.C18960nH;
import p000X.C20050pB;

/* loaded from: classes.dex */
public class BreakpadExtraManager {
    public static native boolean appendSessionIdInTombstone(String str);

    static {
        try {
            C20050pB.loadLibrary("breakpad_extra");
        } catch (UnsatisfiedLinkError e) {
            C18960nH.A0H("BreakpadExtra", "Failed to load breakpad extra jni library: ", e);
        }
    }
}
