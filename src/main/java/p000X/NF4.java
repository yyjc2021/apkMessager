package p000X;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NF4 {
    public static final NF4 A03 = new NF4();
    public volatile boolean A01;
    public final LinkedBlockingQueue A00 = new LinkedBlockingQueue(200);
    public volatile boolean A02 = true;

    public final void A00(String str, String str2, String str3, String str4, Throwable th, Object... objArr) {
        C18O.A1O(str, 0, objArr);
        if (this.A01) {
            return;
        }
        if ((str2.equals("player") && this.A02) || str.length() == 0 || str2.length() == 0) {
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue = this.A00;
        MY9 my9 = new MY9();
        my9.A02 = str;
        my9.A04 = str2;
        my9.A03 = str3;
        my9.A06 = th;
        my9.A01 = str4;
        my9.A07 = objArr;
        my9.A00 = System.currentTimeMillis();
        String name = Thread.currentThread().getName();
        C24750yX.A0C(name);
        my9.A05 = name;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        linkedBlockingQueue.offer(my9);
        NP0 np0 = NP0.A09;
        if (np0.A08.get()) {
            ScheduledExecutorService scheduledExecutorService = np0.A06;
            if (scheduledExecutorService == null) {
                C24750yX.A0O("scheduler");
                throw C0RU.createAndThrow();
            }
            scheduledExecutorService.execute(new O96(np0));
        }
    }
}
