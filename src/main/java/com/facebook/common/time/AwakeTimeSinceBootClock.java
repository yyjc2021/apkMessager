package com.facebook.common.time;

import java.util.concurrent.TimeUnit;
import p000X.C0Js;

/* loaded from: classes.dex */
public class AwakeTimeSinceBootClock implements C0Js {
    public static final AwakeTimeSinceBootClock INSTANCE = new AwakeTimeSinceBootClock();

    public static AwakeTimeSinceBootClock get() {
        return INSTANCE;
    }

    @Override // p000X.C0Js
    public /* synthetic */ long now() {
        return TimeUnit.NANOSECONDS.toMillis(nowNanos());
    }

    @Override // p000X.C0Js
    public long nowNanos() {
        return System.nanoTime();
    }
}
