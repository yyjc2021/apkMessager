package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.quicklog.QuickPerformanceLoggerGKs;

/* renamed from: X.1HQ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1HQ {
    public static final C1HQ A08 = new C1HQ();
    public final AwakeTimeSinceBootClock A00;
    public final C1HN A01;
    public final InterfaceC25060zl A02;
    public final C1HS A03;
    public final C1HR A04;
    public final QuickPerformanceLoggerGKs A05;
    public final C1FT A06;
    public final InterfaceC09520Lc[] A07;

    public C1HQ(AwakeTimeSinceBootClock awakeTimeSinceBootClock, C1HN c1hn, InterfaceC25060zl interfaceC25060zl, QuickPerformanceLoggerGKs quickPerformanceLoggerGKs, C1FT c1ft, InterfaceC09520Lc[] interfaceC09520LcArr) {
        this.A00 = awakeTimeSinceBootClock;
        this.A07 = interfaceC09520LcArr;
        this.A02 = interfaceC25060zl;
        this.A01 = c1hn;
        this.A06 = c1ft;
        this.A05 = quickPerformanceLoggerGKs;
        this.A04 = new C1HR(awakeTimeSinceBootClock, c1hn, interfaceC25060zl, quickPerformanceLoggerGKs, c1ft, interfaceC09520LcArr);
        this.A03 = new C1HS(interfaceC25060zl, c1ft, interfaceC09520LcArr);
    }

    public void A00(C0FE c0fe, C06S c06s, InterfaceC09780Mr interfaceC09780Mr, String str, int i, long j, long j2, boolean z) {
        InterfaceC09520Lc[] interfaceC09520LcArr;
        C1HR c1hr = this.A04;
        if (c1hr != null) {
            long jA02 = c1hr.A02(interfaceC09780Mr.getMarkerId(), interfaceC09780Mr.getFlags());
            if (jA02 == 0 || (interfaceC09520LcArr = ((AbstractC88764Bu) c1hr).A02) == null) {
                return;
            }
            long jNowNanos = c0fe == null ? 0L : c1hr.A02.nowNanos();
            int i2 = 0;
            long j3 = 1;
            int i3 = 0;
            while (i2 < interfaceC09520LcArr.length) {
                if ((jA02 & j3) != 0) {
                    interfaceC09520LcArr[i2].onMarkerPoint(interfaceC09780Mr, str, c06s, j, j2, z, i);
                    i3++;
                    if (c0fe != null) {
                        long jNowNanos2 = c1hr.A02.nowNanos();
                        String name = interfaceC09520LcArr[i2].getName();
                        C24750yX.A0G(name, 0);
                        c0fe.A0O.add(name);
                        C18N.A1R(c0fe.A0P, jNowNanos2 - jNowNanos);
                        jNowNanos = jNowNanos2;
                    }
                }
                i2++;
                j3 <<= 1;
            }
            C1HN c1hn = c1hr.A03;
            if (c1hn == null || i3 == 0) {
                return;
            }
            c1hn.A06.getAndAdd(i3);
        }
    }

    public void A01(C0FE c0fe, InterfaceC09780Mr interfaceC09780Mr) {
        C1HR c1hr = this.A04;
        if (c1hr != null) {
            C1HR.A00(c0fe, interfaceC09780Mr, c1hr, 5);
        }
    }

    public boolean A02(C063105o c063105o, int i) {
        C1HS c1hs = this.A03;
        if (c1hs != null) {
            return (c1hs.A02(i, 0) == 0 && (c063105o == null || c1hs.A02(c063105o.A00, 0) == 0)) ? false : true;
        }
        return false;
    }

    public boolean A03(C063105o c063105o, int i, int i2) {
        C1HS c1hs;
        C1HR c1hr = this.A04;
        if (c1hr == null || (c1hs = this.A03) == null) {
            return false;
        }
        return (c1hr.A02(i, i2) == 0 && (c063105o == null || c1hr.A02(c063105o.A00, i2) == 0) && c1hs.A02(i, 0) == 0 && (c063105o == null || c1hs.A02(c063105o.A00, 0) == 0)) ? false : true;
    }

    public C1HQ() {
        this.A00 = null;
        this.A07 = null;
        this.A02 = null;
        this.A01 = null;
        this.A06 = null;
        this.A04 = null;
        this.A03 = null;
        this.A05 = null;
    }
}
