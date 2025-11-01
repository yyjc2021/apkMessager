package com.facebook.wellbeing.timeinapp.jnibindings;

import android.database.sqlite.SQLiteDatabase;
import com.facebook.jni.HybridData;
import com.facebook.xanalytics.XAnalyticsHolder;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ScheduledExecutorService;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public abstract class TimeInAppControllerWrapper {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("timeinapp-jni");
    }

    private native void dispatchHybrid(int i);

    private native void dispatchWithTimestampHybrid(int i, long j);

    private native void initControllerHybrid(ScheduledExecutorService scheduledExecutorService, SQLiteDatabase sQLiteDatabase, XAnalyticsHolder xAnalyticsHolder, int i, int i2);

    public static native HybridData initHybrid();

    public static native HybridData initWithParam(boolean z);

    private native void queryIntervalsHybrid(long j, long j2, TimeInAppIntervalList timeInAppIntervalList);

    private native void queryIntervalsWithEventHybrid(long j, long j2, TimeInAppIntervalWithEventList timeInAppIntervalWithEventList);

    public native SettableFuture fetchDailyTimeInAppHybrid(long j);

    public native String getCurrentState();

    public native int[] getDailyTimeInApp(long j);

    public native int[] getDailyTimeInAppUtc(long j, long j2);

    public native long getTimeInApp(long j, long j2);

    public native void setHeartbeatCallbackHybrid(HeartbeatCallback heartbeatCallback);

    public native void setReminder(TimeInAppReminder timeInAppReminder, int i);

    public native void setSessionTrigger(String str, int i, TimeInAppReminder timeInAppReminder);

    public native void setValidateHeartBeatGap(boolean z);
}
