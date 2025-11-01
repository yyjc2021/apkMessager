package com.facebook.jni;

import p000X.C0DX;
import p000X.C17950lL;

/* loaded from: classes.dex */
public class Countable {
    public long mInstance = 0;

    public native void dispose();

    static {
        C17950lL.loadLibrary("fb");
    }

    public void finalize() {
        int iA03 = C0DX.A03(-1205671323);
        dispose();
        C0DX.A09(-2037648308, iA03);
    }
}
