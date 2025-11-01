package com.facebook.pando;

import com.facebook.jni.HybridClassBase;
import p000X.C20050pB;
import p000X.C85203xn;

/* loaded from: classes2.dex */
public final class PandoConsistencyStackJNI extends HybridClassBase {
    public static final C85203xn Companion = new C85203xn();

    static {
        C20050pB.loadLibrary("pando-jni");
    }

    public static final native PandoConsistencyStackJNI create(boolean z, boolean z2, int i, boolean z3);
}
