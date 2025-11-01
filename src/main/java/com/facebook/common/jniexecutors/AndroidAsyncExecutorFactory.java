package com.facebook.common.jniexecutors;

import com.facebook.jni.HybridData;
import java.util.concurrent.ScheduledExecutorService;
import p000X.C17950lL;

/* loaded from: classes2.dex */
public class AndroidAsyncExecutorFactory {
    public static final AndroidAsyncExecutorFactory $redex_init_class = null;
    public final HybridData mHybridData;

    static {
        C17950lL.loadLibrary("jniexecutors");
    }

    public AndroidAsyncExecutorFactory(ScheduledExecutorService scheduledExecutorService) {
        this.mHybridData = initHybrid(scheduledExecutorService);
    }

    public static native HybridData initHybrid(ScheduledExecutorService scheduledExecutorService);
}
