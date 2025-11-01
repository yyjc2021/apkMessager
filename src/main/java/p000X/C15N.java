package p000X;

import android.os.Handler;
import android.os.SystemClock;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.15N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C15N {
    public int A00;
    public long A01;
    public Handler A02;
    public InterfaceC09660Lx A03;
    public RealtimeSinceBootClock A04;
    public C10l A05;
    public InterfaceC254211e A06;
    public C0NB A07;
    public C15K A08;
    public C15P A09;
    public Runnable A0A;
    public Runnable A0B;
    public ExecutorService A0C;
    public Future A0D;
    public ScheduledExecutorService A0E;
    public boolean A0F;

    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0086 A[Catch: all -> 0x00e8, PHI: r1
      0x0086: PHI (r1v1 X.15K) = (r1v8 X.15K), (r1v9 X.15K) binds: [B:23:0x0048, B:29:0x007e] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x00e8, blocks: (B:4:0x0002, B:6:0x0009, B:7:0x0010, B:14:0x0024, B:16:0x0028, B:17:0x002e, B:22:0x003c, B:25:0x004c, B:27:0x0050, B:28:0x0056, B:30:0x0080, B:31:0x0086, B:33:0x008e, B:34:0x0094, B:36:0x009c, B:38:0x00a0, B:40:0x00ae, B:41:0x00b5, B:42:0x00b8, B:43:0x00c1, B:45:0x00d6, B:47:0x00e5, B:9:0x0018, B:11:0x001c, B:19:0x0036), top: B:57:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A01() {
        Future<?> futureSubmit;
        try {
            if (this.A08 == null) {
                C18960nH.A0F("ConnectionRetryManager", "next is called before having a strategy.");
            } else if (this.A06.AEl()) {
                Future future = this.A0D;
                if (future == null || future.isDone()) {
                    if (this.A00 == 0) {
                        this.A01 = SystemClock.elapsedRealtime();
                    }
                    if (C10l.A00(this.A05)) {
                        boolean z = this.A0F ? false : true;
                        C15K c15k = this.A08;
                        boolean zBRd = c15k.BRd(z);
                        C15O c15oBG2 = c15k.BG2();
                        C15O c15o = C15O.BACK_TO_BACK;
                        C15K c15k2 = c15k;
                        if (zBRd) {
                            int iBlP = c15k2.BlP(z);
                            Future future2 = this.A0D;
                            if (future2 != null) {
                                future2.cancel(false);
                                this.A0D = null;
                            }
                            this.A00++;
                            if (iBlP <= 0) {
                                Handler handler = this.A02;
                                if (handler == null || handler.getLooper().getThread() != Thread.currentThread()) {
                                    futureSubmit = this.A0C.submit(this.A0B);
                                } else {
                                    this.A0B.run();
                                    futureSubmit = C12S.A01;
                                }
                                this.A0D = futureSubmit;
                            } else {
                                Integer numValueOf = Integer.valueOf(iBlP);
                                this.A0D = this.A0E.schedule(this.A0B, iBlP, TimeUnit.SECONDS);
                                InterfaceC09660Lx interfaceC09660Lx = this.A03;
                                if (interfaceC09660Lx != null) {
                                    interfaceC09660Lx.Bes(AnonymousClass002.A08("retry in %d seconds", new Object[]{numValueOf}));
                                }
                            }
                        } else {
                            if (c15oBG2 == c15o) {
                                Future future3 = this.A0D;
                                if (future3 != null) {
                                    future3.cancel(false);
                                    this.A0D = null;
                                }
                                C07780Cf c07780CfA03 = this.A07.A03();
                                int i = c07780CfA03.A03;
                                int i2 = c07780CfA03.A07;
                                int i3 = c07780CfA03.A04;
                                C15M c15m = new C15M();
                                c15m.A01 = i2;
                                c15m.A02 = i3;
                                c15m.A04 = new Random();
                                c15m.A03 = 0;
                                c15m.A00 = i;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A08 = c15m;
                                boolean zBRd2 = c15m.BRd(z);
                                c15k2 = c15m;
                                if (!zBRd2) {
                                }
                            }
                            C18960nH.A0F("ConnectionRetryManager", "No more retry!");
                        }
                    }
                }
            }
        } finally {
        }
    }

    public static void A00(C15N c15n) {
        Future future = c15n.A0D;
        if (future != null) {
            future.cancel(false);
            c15n.A0D = null;
        }
        C07780Cf c07780CfA03 = c15n.A07.A03();
        int i = c07780CfA03.A05;
        int i2 = c07780CfA03.A08;
        int i3 = c07780CfA03.A06;
        C15L c15l = new C15L();
        c15l.A00 = i;
        c15l.A01 = i2;
        c15l.A03 = i3;
        c15l.A02 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c15n.A08 = c15l;
        C15P c15p = c15n.A09;
        c15p.A01 = -2;
        c15p.A00 = c15p.A02;
        c15n.A00 = 0;
    }
}
