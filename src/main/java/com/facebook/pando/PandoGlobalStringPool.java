package com.facebook.pando;

import com.facebook.jni.HybridClassBase;
import p000X.C20050pB;
import p000X.C3EQ;

/* loaded from: classes2.dex */
public final class PandoGlobalStringPool extends HybridClassBase {
    public static final C3EQ Companion = new C3EQ();

    static {
        C20050pB.loadLibrary("pando-jni");
    }

    public static final native void enablePoolShortStrings();

    public static final native void enableStringPooling();

    public static final native void initialize();
}
