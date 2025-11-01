package p000X;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes10.dex */
public final class RU3 implements Runnable {
    public static final String __redex_internal_original_name = "ARFrameLiteRenderer$displayFrame$1$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ RBR A01;
    public final /* synthetic */ CountDownLatch A02;

    public RU3(RBR rbr, CountDownLatch countDownLatch, long j) {
        this.A01 = rbr;
        this.A00 = j;
        this.A02 = countDownLatch;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0043 A[Catch: all -> 0x005f, TryCatch #3 {, blocks: (B:7:0x0017, B:10:0x001f, B:12:0x0023, B:14:0x0031, B:24:0x0055, B:16:0x0036, B:17:0x0039, B:21:0x004a, B:23:0x004e, B:20:0x0043, B:18:0x003a, B:13:0x0025), top: B:42:0x0017, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e A[Catch: all -> 0x005f, TryCatch #3 {, blocks: (B:7:0x0017, B:10:0x001f, B:12:0x0023, B:14:0x0031, B:24:0x0055, B:16:0x0036, B:17:0x0039, B:21:0x004a, B:23:0x004e, B:20:0x0043, B:18:0x003a, B:13:0x0025), top: B:42:0x0017, outer: #0, inners: #1 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        try {
            Object objA0h = AbstractC93744aC.A0h(this.A01.A0P, 0);
            if (objA0h == null) {
                throw AnonymousClass001.A0O();
            }
            R6H r6h = (R6H) objA0h;
            long j = this.A00;
            try {
                AbstractC53794QbQ.A01("displayFrame");
                synchronized (r6h.A0F) {
                    AbstractC51048OjA abstractC51048OjA = r6h.A0K;
                    InterfaceC55992Rtt interfaceC55992Rtt = r6h.A05;
                    if (abstractC51048OjA != null) {
                        if (interfaceC55992Rtt == null) {
                            r6h.A0E.A00(PhV.A0d);
                        } else if (r6h.A08) {
                            r6h.A08 = false;
                            try {
                                abstractC51048OjA.A05();
                                abstractC51048OjA.A04(j);
                                abstractC51048OjA.A03();
                                r6h.A0L = true;
                                interfaceC55992Rtt.makeCurrent();
                            } catch (Throwable th) {
                                interfaceC55992Rtt.makeCurrent();
                                throw th;
                            }
                        }
                        if (!r6h.A08) {
                            r6h.A0E.A00(PhV.A0c);
                        }
                    } else {
                        r6h.A0E.A00(PhV.A0e);
                        if (interfaceC55992Rtt == null) {
                        }
                        if (!r6h.A08) {
                        }
                    }
                }
                AbstractC53794QbQ.A00();
            } catch (Throwable th2) {
                AbstractC53794QbQ.A00();
            }
        } finally {
            this.A02.countDown();
        }
    }
}
