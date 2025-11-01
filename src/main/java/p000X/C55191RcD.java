package p000X;

import java.io.IOException;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* renamed from: X.RcD */
/* loaded from: classes10.dex */
public final class C55191RcD extends Thread {
    public static final String __redex_internal_original_name = "AsyncTimeout$Watchdog";

    public C55191RcD() {
        super("Okio Watchdog");
        setDaemon(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x0044 A[SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws IOException {
        C55496Riq c55496Riq;
        while (true) {
            try {
                synchronized (C55496Riq.class) {
                    C55496Riq c55496Riq2 = C55496Riq.A03;
                    c55496Riq = c55496Riq2.A01;
                    long jNanoTime = System.nanoTime();
                    if (c55496Riq == null) {
                        C55496Riq.class.wait(C55496Riq.A04);
                        c55496Riq2 = C55496Riq.A03;
                        if (c55496Riq2.A01 == null && AbstractC50863Ofy.A0J(jNanoTime) >= C55496Riq.A05) {
                            c55496Riq = c55496Riq2;
                            if (c55496Riq != c55496Riq2) {
                                C55496Riq.A03 = null;
                                return;
                            }
                        }
                    } else {
                        long j = c55496Riq.A00 - jNanoTime;
                        if (j > 0) {
                            long j2 = j / 1000000;
                            C55496Riq.class.wait(j2, (int) (j - (1000000 * j2)));
                        } else {
                            c55496Riq2.A01 = c55496Riq.A01;
                            c55496Riq.A01 = null;
                            if (c55496Riq != c55496Riq2) {
                            }
                        }
                    }
                }
            } catch (InterruptedException | RejectedExecutionException unused) {
            }
            if (c55496Riq instanceof C55493Rin) {
                C55493Rin c55493Rin = (C55493Rin) c55496Riq;
                try {
                    c55493Rin.A00.close();
                } catch (AssertionError e) {
                    th = e;
                    if (th.getCause() == null || th.getMessage() == null || !th.getMessage().contains("getsockname failed")) {
                        throw th;
                    }
                    C5MS.A00.log(Level.WARNING, AnonymousClass001.A0b(c55493Rin.A00, AnonymousClass001.A0n("Failed to close timed out socket ")), (Throwable) th);
                } catch (Exception e2) {
                    C5MS.A00.log(Level.WARNING, AnonymousClass001.A0b(c55493Rin.A00, AnonymousClass001.A0n("Failed to close timed out socket ")), (Throwable) e2);
                }
            } else if (c55496Riq instanceof C55494Rio) {
                C53781Qb3 c53781Qb3 = ((C55494Rio) c55496Riq).A00;
                c53781Qb3.A06(PfW.CANCEL);
                RJX rjx = c53781Qb3.A07;
                synchronized (rjx) {
                    try {
                        long j3 = rjx.A06;
                        long j4 = rjx.A04;
                        if (j3 >= j4) {
                            rjx.A04 = j4 + 1;
                            rjx.A05 = System.nanoTime() + 1000000000;
                            rjx.A0E.execute(new C55467RiN(rjx, rjx.A09));
                        }
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
            } else if (c55496Riq instanceof C55492Rim) {
                ((C55492Rim) c55496Riq).A00.A04();
            }
        }
    }
}
