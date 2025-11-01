package com.facebook.mantle.messenger;

import com.facebook.jni.HybridData;
import com.facebook.models.ModelLoader;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ScheduledExecutorService;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class MessengerMantle {
    public static final MessengerMantle $redex_init_class = null;
    public HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mantle");
    }

    public static native HybridData initHybrid(Object obj, ScheduledExecutorService scheduledExecutorService, ScheduledExecutorService scheduledExecutorService2, String str, ModelLoader modelLoader);

    private native SettableFuture nativeRunMantleWithConfigStr(String str, String str2, ImmutableMap immutableMap);

    public ListenableFuture runMantleWithConfigStr(String str, String str2, ImmutableMap immutableMap) {
        return nativeRunMantleWithConfigStr(str, str2, immutableMap);
    }
}
