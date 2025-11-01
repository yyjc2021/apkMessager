package com.facebook.common.time;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import p000X.C0Js;

/* loaded from: classes.dex */
public class RealtimeSinceBootClock implements C0Js {
    public static final RealtimeSinceBootClock A00 = new RealtimeSinceBootClock();

    public static RealtimeSinceBootClock get() {
        return A00;
    }

    @Override // p000X.C0Js
    public long nowNanos() {
        return TimeUnit.MILLISECONDS.toNanos(now());
    }

    @Override // p000X.C0Js
    public long now() {
        return SystemClock.elapsedRealtime();
    }
}
