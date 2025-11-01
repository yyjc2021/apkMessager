package com.facebook.errorreporting.lacrima.common.oomscorereader;

import p000X.C20050pB;

/* loaded from: classes.dex */
public abstract class NativeOomScoreReader {
    private native void readValues(int i, Object obj, boolean z);

    static {
        C20050pB.loadLibrary("native_oomscorereader");
    }
}
