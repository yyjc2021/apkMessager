package com.instagram.iglu.debug;

import p000X.C20050pB;

/* loaded from: classes5.dex */
public final class DebugFilterIO {
    public static final DebugFilterIO INSTANCE = new DebugFilterIO();

    static {
        C20050pB.loadLibrary("iglu-filter-debug");
    }

    public static final native void setDebugFilterIOEnabled(boolean z);
}
