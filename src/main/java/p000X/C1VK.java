package p000X;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1VK */
/* loaded from: classes2.dex */
public final class C1VK extends AbstractC63122tM {
    public C30651Ow A00;
    public final C273418w A01 = C273518x.A00(16431);
    public final C273418w A02 = C273518x.A00(16494);

    public static final void A00(final C1VK c1vk) {
        final C30651Ow c30651Ow = c1vk.A00;
        if (c30651Ow != null) {
            ((ScheduledExecutorService) c1vk.A01.A00.get()).schedule(new Runnable() { // from class: X.4C2
                public static final String __redex_internal_original_name = "BgColdStartNotificationTracker$scheduleEndMarkerOnTimeout$1$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C1VK c1vk2 = c1vk;
                    c1vk2.A09(c30651Ow, "timeout", C273418w.A01(((AbstractC63122tM) c1vk2).A00));
                }
            }, 60000L, TimeUnit.MILLISECONDS);
        }
    }
}
