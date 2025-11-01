package p000X;

import android.os.Handler;
import android.os.SystemClock;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0bg */
/* loaded from: classes.dex */
public final class RunnableC13340bg implements Runnable, InterfaceC13110bJ {
    public static final String __redex_internal_original_name = "MessageExecutionMonitor";
    public long A00;
    public final InterfaceC13260bY A01;
    public final List A02;
    public final boolean A03;
    public final long A04;
    public final Handler A05;
    public final C13610c8 A06;

    public void A00(long j, boolean z) {
        if (C13130bL.A02.A01.get()) {
            this.A00 = SystemClock.uptimeMillis() + j;
            this.A05.postDelayed(this, j);
            if (z) {
                Iterator it = this.A02.iterator();
                while (it.hasNext()) {
                    ((InterfaceC13520by) it.next()).DHL();
                }
            }
        }
    }

    @Override // p000X.InterfaceC13110bJ
    public void ARy(boolean z) {
        Handler handler = this.A05;
        if (!z) {
            handler.removeCallbacks(this);
        } else {
            handler.removeCallbacks(this);
            A00(0L, false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        long j;
        InterfaceC13260bY interfaceC13260bY = this.A01;
        C13320be c13320beAhi = interfaceC13260bY.Ahi();
        if (c13320beAhi == null || ((C13160bO) c13320beAhi).A05 != -1) {
            j = this.A04;
        } else {
            List list = c13320beAhi.A0A;
            if ((list == null ? 0 : list.size()) >= 5) {
                A00(this.A04, false);
                return;
            }
            long j2 = this.A04;
            long j3 = (r1 + 1) * j2;
            long jA01 = c13320beAhi.A01();
            if (jA01 >= j3) {
                long j4 = this.A00;
                long j5 = jA01 - j3;
                while (j5 > j2) {
                    j5 -= j2;
                }
                A00(j2 - j5, false);
                C13280ba c13280ba = new C13280ba();
                long jUptimeMillis = SystemClock.uptimeMillis();
                c13280ba.A02 = jUptimeMillis;
                c13280ba.A00 = jUptimeMillis - j4;
                Thread thread = c13320beAhi.A09;
                if (thread != null) {
                    try {
                        c13280ba.A04 = thread.getState().name();
                        c13280ba.A06 = C13130bL.A02.A01.get();
                        StackTraceElement[] stackTrace = thread.getStackTrace();
                        c13280ba.A07 = stackTrace;
                        if (AnonymousClass001.A1O((((C13160bO) c13320beAhi).A05 > (-1L) ? 1 : (((C13160bO) c13320beAhi).A05 == (-1L) ? 0 : -1)))) {
                            C13620c9 c13620c9 = new C13620c9();
                            Iterator it = this.A02.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                InterfaceC13520by interfaceC13520by = (InterfaceC13520by) it.next();
                                if (((C13160bO) c13320beAhi).A05 != -1) {
                                    c13280ba.A05 = true;
                                    break;
                                }
                                long jUptimeMillis2 = SystemClock.uptimeMillis();
                                interfaceC13520by.AEK(c13620c9, stackTrace);
                                long jUptimeMillis3 = SystemClock.uptimeMillis() - jUptimeMillis2;
                                if (this.A03) {
                                    Map mapA0w = ((AbstractC13570c4) c13620c9).A0F;
                                    if (mapA0w == null) {
                                        mapA0w = AnonymousClass001.A0w();
                                        ((AbstractC13570c4) c13620c9).A0F = mapA0w;
                                    }
                                    AnonymousClass001.A1B(interfaceC13520by, jUptimeMillis3, mapA0w);
                                }
                            }
                            c13280ba.A03 = c13620c9;
                        } else {
                            c13280ba.A05 = true;
                        }
                    } catch (Throwable unused) {
                    }
                    c13280ba.A01 = SystemClock.uptimeMillis();
                    List listA0t = c13320beAhi.A0A;
                    if (listA0t == null) {
                        listA0t = AnonymousClass001.A0t();
                        c13320beAhi.A0A = listA0t;
                    }
                    listA0t.add(c13280ba);
                    interfaceC13260bY.BkC(c13320beAhi);
                    return;
                }
                return;
            }
            j = j3 - jA01;
        }
        A00(j, true);
    }

    public RunnableC13340bg(InterfaceC13260bY interfaceC13260bY, AbstractC12840as abstractC12840as, C13610c8 c13610c8, List list) {
        this.A01 = interfaceC13260bY;
        this.A02 = list;
        this.A06 = c13610c8;
        C0PW c0pw = C0PW.A02;
        if (c0pw == null) {
            c0pw = new C0PW();
            C0PW.A02 = c0pw;
        }
        this.A05 = c0pw.A00;
        this.A04 = abstractC12840as.A00();
        this.A03 = abstractC12840as.A07();
        C13130bL.A02.A00(this);
    }
}
