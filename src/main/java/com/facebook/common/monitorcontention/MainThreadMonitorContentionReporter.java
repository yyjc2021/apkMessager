package com.facebook.common.monitorcontention;

import p000X.C20050pB;

/* loaded from: classes5.dex */
public final class MainThreadMonitorContentionReporter {
    public static final MainThreadMonitorContentionReporter INSTANCE = new MainThreadMonitorContentionReporter();

    static {
        C20050pB.loadLibrary("monitorcontention");
    }

    public static final native int start(long j);

    public static final native long stop();
}
