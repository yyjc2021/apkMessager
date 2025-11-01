package com.facebook.common.earlystartupperf;

import p000X.C20050pB;

/* loaded from: classes.dex */
public final class Odex {
    public static final Odex INSTANCE = new Odex();

    public static final native int getOdexSize(boolean z);

    static {
        C20050pB.loadLibrary("earlystartupperf-jni");
    }
}
