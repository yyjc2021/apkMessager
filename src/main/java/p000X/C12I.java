package p000X;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.12I, reason: invalid class name */
/* loaded from: classes.dex */
public interface C12I extends ScheduledExecutorService, ExecutorService {
    C12O Ctu(Runnable runnable, TimeUnit timeUnit, long j);
}
