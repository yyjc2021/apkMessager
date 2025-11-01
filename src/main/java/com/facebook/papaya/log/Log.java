package com.facebook.papaya.log;

import p000X.C20050pB;

/* loaded from: classes4.dex */
public class Log {
    static {
        C20050pB.loadLibrary("papaya-log");
    }

    public static native void nativeAddLogSink(String str, int i, LogSink logSink);

    public static native void nativeRemoveLogSink(String str);
}
