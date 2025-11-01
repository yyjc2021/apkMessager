package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0zU */
/* loaded from: classes.dex */
public final class C0zU {
    public int A00;
    public int A01;
    public long A03;
    public final C064606f A06;
    public final Map A04 = new ConcurrentHashMap();
    public final Set A05 = AnonymousClass001.A0x();
    public int A02 = 80;

    private synchronized void A03(C0zT c0zT, InterfaceC09780Mr interfaceC09780Mr, boolean z) {
        c0zT.A01++;
        c0zT.A02 = interfaceC09780Mr.getMarkerId();
        c0zT.A0A = interfaceC09780Mr.BcL();
        c0zT.A09 = z;
        long j = c0zT.A06;
        long jB11 = interfaceC09780Mr.B11();
        c0zT.A03 = 0;
        c0zT.A00 = 0;
        c0zT.A04 = jB11;
        c0zT.A05 = jB11;
        c0zT.A07 = 0L;
        c0zT.A08 = 0L;
        A05(this, interfaceC09780Mr, j);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r8v0 X.0zU) */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0033 A[Catch: all -> 0x004a, TryCatch #0 {, blocks: (B:31:0x0001, B:33:0x000f, B:34:0x0012, B:36:0x0017, B:38:0x001d, B:39:0x0020, B:40:0x0023, B:42:0x0033, B:43:0x0037, B:45:0x003d, B:46:0x0041), top: B:54:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void A04(C0zU c0zU, InterfaceC09780Mr interfaceC09780Mr) {
        Set set;
        synchronized (c0zU) {
            C0zT c0zTA01 = A01(c0zU, interfaceC09780Mr);
            if (c0zTA01.A03 == 0) {
                c0zU.A03(c0zTA01, interfaceC09780Mr, false);
            }
            if (c0zTA01.A09) {
                if (!c0zU.A06(c0zTA01)) {
                    A02(c0zTA01, c0zU);
                    c0zU.A03(c0zTA01, interfaceC09780Mr, false);
                }
                c0zTA01.A03++;
                set = c0zU.A05;
                if (set.size() > 10000) {
                    set.clear();
                }
            } else {
                if (c0zU.A06(c0zTA01)) {
                    c0zU.A03(c0zTA01, interfaceC09780Mr, true);
                } else if (c0zTA01.A03 > c0zU.A00) {
                    c0zU.A03(c0zTA01, interfaceC09780Mr, false);
                }
                c0zTA01.A03++;
                set = c0zU.A05;
                if (set.size() > 10000) {
                }
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.0zU) */
    @NeverInline
    public static synchronized boolean A07(C0zU c0zU, InterfaceC09780Mr interfaceC09780Mr) {
        synchronized (c0zU) {
            if (c0zU.A05.contains(InterfaceC09780Mr.A00(interfaceC09780Mr))) {
                return false;
            }
            return c0zU.A06(A01(c0zU, interfaceC09780Mr));
        }
    }

    @NeverInline
    public static long A00(String str) {
        return ((str == null ? 0 : str.length()) * 4) + 12;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r28v0 X.0zU) */
    public static synchronized void A02(C0zT c0zT, C0zU c0zU) {
        synchronized (c0zU) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("{");
            sbA0k.append("\"start_count\":");
            sbA0k.append(c0zT.A03);
            sbA0k.append(",\"event_count\":");
            sbA0k.append(c0zT.A00);
            sbA0k.append(",\"sum_size\":");
            sbA0k.append(c0zT.A08);
            sbA0k.append(",\"sum_duration_ms\":");
            sbA0k.append(TimeUnit.NANOSECONDS.toMillis(c0zT.A07));
            String strA0e = AnonymousClass001.A0e("}", sbA0k);
            int i = c0zT.A01;
            C064606f c064606f = c0zU.A06;
            C064606f.A03(c064606f, c0zT.A02, i, i, c0zT.A04, c0zT.A0A, false, true);
            C064606f.A04(c064606f, "summary", strA0e, c0zT.A02, i, i, c0zT.A04, (short) 0, c0zT.A0A);
            C064606f.A01(c064606f, c0zT.A02, i, i, 0, c0zT.A05, (short) 0, c0zT.A0A, false, true);
        }
    }

    private boolean A06(C0zT c0zT) {
        if (c0zT.A00 > this.A00) {
            return false;
        }
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (timeUnit.toMillis(c0zT.A05 - c0zT.A04) <= this.A03) {
            return c0zT.A03 <= this.A01 ? c0zT.A09 : ((double) c0zT.A08) / (((double) timeUnit.toMillis(Math.abs(c0zT.A05 - c0zT.A04))) + 1.0d) > ((double) this.A02);
        }
        return false;
    }

    @NeverInline
    public C0zU(C064606f c064606f) {
        this.A06 = c064606f;
    }

    public static C0zT A01(C0zU c0zU, InterfaceC09780Mr interfaceC09780Mr) {
        int markerId = interfaceC09780Mr.getMarkerId();
        Map map = c0zU.A04;
        Integer numValueOf = Integer.valueOf(markerId);
        C0zT c0zT = (C0zT) map.get(numValueOf);
        if (c0zT != null) {
            return c0zT;
        }
        C0zT c0zT2 = new C0zT();
        map.put(numValueOf, c0zT2);
        return c0zT2;
    }

    public static void A05(C0zU c0zU, InterfaceC09780Mr interfaceC09780Mr, long j) {
        C0zT c0zTA01 = A01(c0zU, interfaceC09780Mr);
        if (c0zTA01.A09 && c0zU.A05.contains(InterfaceC09780Mr.A00(interfaceC09780Mr))) {
            return;
        }
        long jB11 = interfaceC09780Mr.B11();
        long jAkn = interfaceC09780Mr.Akn();
        c0zTA01.A05 = jB11;
        c0zTA01.A06 = j;
        c0zTA01.A08 += j;
        c0zTA01.A07 += jAkn;
        c0zTA01.A00++;
    }
}
