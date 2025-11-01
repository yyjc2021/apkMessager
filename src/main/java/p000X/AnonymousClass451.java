package p000X;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.451, reason: invalid class name */
/* loaded from: classes3.dex */
public interface AnonymousClass451 extends ScheduledExecutorService, AnonymousClass469 {
    /* renamed from: Ctv */
    InterfaceScheduledFutureC90124Ik schedule(Runnable command, TimeUnit delay, long unit);

    /* renamed from: Ctx */
    InterfaceScheduledFutureC90124Ik schedule(Callable callable, TimeUnit delay, long unit);
}
