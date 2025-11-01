package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4VI, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4VI {
    public long A00;
    public ScheduledFuture A01;
    public final long A02;
    public final ScheduledExecutorService A03;
    public final C0K4 A04;

    @NeverInline
    public C4VI(ScheduledExecutorService scheduledExecutorService, long j) {
        C24750yX.A0G(scheduledExecutorService, 2);
        this.A02 = j;
        this.A03 = scheduledExecutorService;
        this.A04 = AnonymousClass016.A01(C4YQ.A00);
        if (j < 0) {
            throw C18N.A0k();
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.4VI) */
    public static final synchronized void A00(final C4VI c4vi, Runnable runnable) {
        synchronized (c4vi) {
            C02M.A05("TaskExecutorWithCoolDown.executeTaskWithCoolDown", 1150484849);
            try {
                ScheduledExecutorService scheduledExecutorService = c4vi.A03;
                scheduledExecutorService.execute(runnable);
                Object value = c4vi.A04.getValue();
                C24750yX.A0C(value);
                c4vi.A00 = ((C0Js) value).now();
                c4vi.A01 = scheduledExecutorService.schedule(new Runnable() { // from class: X.4XW
                    public static final String __redex_internal_original_name = "TaskExecutorWithCoolDown$executeTaskWithCoolDown$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.A00.A01 = null;
                    }
                }, c4vi.A02, TimeUnit.MILLISECONDS);
                C02M.A00(2052291812);
            } catch (Throwable th) {
                C02M.A00(924815182);
                throw th;
            }
        }
    }
}
