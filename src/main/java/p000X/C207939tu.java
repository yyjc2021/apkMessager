package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.9tu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C207939tu {
    public static final AwakeTimeSinceBootClock A05;
    public C208759vx A00;
    public C200039d5 A01;
    public Runnable A02;
    public ScheduledExecutorService A03;
    public ScheduledFuture A04;

    static {
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C24750yX.A0C(awakeTimeSinceBootClock);
        A05 = awakeTimeSinceBootClock;
    }
}
