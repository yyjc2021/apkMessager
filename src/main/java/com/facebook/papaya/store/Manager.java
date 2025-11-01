package com.facebook.papaya.store;

import com.facebook.papaya.log.LogSink;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AnonymousClass001;
import p000X.C20050pB;

/* loaded from: classes10.dex */
public final class Manager {
    public static final Map sStores;

    static {
        C20050pB.loadLibrary("papaya-store");
        sStores = AnonymousClass001.A0w();
    }

    public static native void nativeAddLogSink(String str, int i, LogSink logSink);

    public static native PapayaStore nativeRegisterStore(String str, ScheduledExecutorService scheduledExecutorService, Map map, String str2, Long l);

    public static native void nativeRemoveLogSink(String str);

    public static native void nativeUnregisterStore(String str);
}
