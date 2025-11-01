package com.facebook.papaya.mldw;

import com.facebook.papaya.log.LogSink;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class Manager {
    public static final Map sHosts;

    static {
        C20050pB.loadLibrary("papaya-mldw");
        sHosts = AnonymousClass001.A0w();
    }

    public static synchronized Host getHost(int i) {
        return (Host) AbstractC93744aC.A0h(sHosts, i);
    }

    public static native void nativeAddLogSink(String str, int i, LogSink logSink);

    public static native SettableFuture nativeCleanup(int i);

    public static native Host nativeRegisterHost(int i, ScheduledExecutorService scheduledExecutorService, String str, ITransport iTransport, ImmutableList immutableList, ISerializer iSerializer);

    public static native void nativeRemoveLogSink(String str);

    public static native void nativeUnregisterHost(int i);

    public static synchronized Host registerHost(int i, ScheduledExecutorService scheduledExecutorService, String str, ITransport iTransport, ImmutableList immutableList) {
        Host host;
        try {
            Integer numValueOf = Integer.valueOf(i);
            Map map = sHosts;
            if (!map.containsKey(numValueOf)) {
                map.put(numValueOf, nativeRegisterHost(i, scheduledExecutorService, str, iTransport, null, null));
            }
            host = (Host) map.get(numValueOf);
            Preconditions.checkNotNull(host);
        } finally {
        }
        return host;
    }

    public static synchronized void unregisterHost(int i) {
        Map map = sHosts;
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
            map.remove(numValueOf);
            nativeUnregisterHost(i);
        }
    }
}
