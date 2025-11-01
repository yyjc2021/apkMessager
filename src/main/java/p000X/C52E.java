package p000X;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.52E, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C52E implements ThreadFactory {
    public final int A00;
    public final String A01;
    public final AtomicInteger A02 = new AtomicInteger(1);

    public C52E(int i, String str) {
        this.A00 = i;
        this.A01 = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        RQP rqp = new RQP(this, runnable);
        String strA0h = AbstractC10760Rg.A0h(this.A01, " #", this.A02.getAndIncrement());
        C24750yX.A0G(strA0h, 2);
        return new C21679AWb(rqp, strA0h);
    }
}
