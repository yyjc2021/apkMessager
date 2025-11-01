package p000X;

import android.os.SystemClock;

/* renamed from: X.0P1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0P1 extends C0Kd {
    public final C0P2 A00 = new C0P2();
    public final C0P2 A01 = new C0P2();

    public synchronized void A05(Integer num, String str) {
        C0P2 c0p2 = this.A01;
        if (c0p2.appWakeups.containsKey(str)) {
            AbstractC09940Nm.A00("AppWakeupMetricsCollector", AbstractC10760Rg.A12("Wakeup started again without ending for ", str, " (", AbstractC14590dr.A00(num), ")"), null);
        } else {
            C0SJ c0sj = c0p2.appWakeups;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C0P3 c0p3 = new C0P3();
            c0p3.A02 = num;
            c0p3.A00 = 1L;
            c0p3.A01 = jElapsedRealtime;
            c0sj.put(str, c0p3);
        }
    }

    public synchronized void A06(String str) {
        C0P2 c0p2 = this.A01;
        if (c0p2.appWakeups.containsKey(str)) {
            C0P3 c0p3 = (C0P3) c0p2.appWakeups.get(str);
            c0p3.A01 = SystemClock.elapsedRealtime() - c0p3.A01;
            C0P2 c0p22 = this.A00;
            if (c0p22.appWakeups.containsKey(str)) {
                ((C0P3) c0p22.appWakeups.get(str)).A01(c0p3, (C0P3) c0p22.appWakeups.get(str));
            } else {
                C0SJ c0sj = c0p22.appWakeups;
                C0P3 c0p32 = new C0P3();
                c0p32.A00(c0p3);
                c0sj.put(str, c0p32);
            }
            c0p2.appWakeups.remove(str);
        }
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C0P2();
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        C0P2 c0p2 = (C0P2) abstractC14600ds;
        synchronized (this) {
            AbstractC14690e1.A00(c0p2);
            c0p2.appWakeups.clear();
            int i = 0;
            while (true) {
                C0P2 c0p22 = this.A00;
                C0SJ c0sj = c0p22.appWakeups;
                if (i < c0sj.size()) {
                    C0P3 c0p3 = new C0P3();
                    c0p3.A00((C0P3) c0sj.A06(i));
                    c0p2.appWakeups.put((String) c0p22.appWakeups.A04(i), c0p3);
                    i++;
                }
            }
        }
        return true;
    }
}
