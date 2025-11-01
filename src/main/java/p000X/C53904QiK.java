package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.QiK */
/* loaded from: classes10.dex */
public final class C53904QiK {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public RXZ A0E;
    public RXZ A0F;
    public RXZ A0G;
    public RXZ A0H;
    public C52719PsB A0I;
    public QSX A0J;
    public String A0K;
    public List A0L;
    public AtomicBoolean A0M;
    public AtomicBoolean A0N;

    public static final double A00(Iterable iterable) {
        C24750yX.A0G(iterable, 0);
        Iterator it = iterable.iterator();
        double dA07 = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dA07 += ECI.A07(it);
            i++;
            if (i < 0) {
                AbstractC16250gj.A1K();
                throw C0RU.createAndThrow();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dA07 / i;
    }

    public static final void A01(C53904QiK c53904QiK, long j) {
        RXZ rxz = c53904QiK.A0F;
        Long lValueOf = Long.valueOf(j);
        rxz.A00(lValueOf);
        c53904QiK.A0G.A00(lValueOf);
        c53904QiK.A0N.set(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C53904QiK c53904QiK, List list, long j) {
        int iHashCode;
        long j2 = j - c53904QiK.A06;
        A01(c53904QiK, j2);
        C52719PsB c52719PsB = c53904QiK.A0I;
        ArrayList arrayList = c52719PsB.A0A;
        Long lValueOf = Long.valueOf(j2);
        arrayList.add(lValueOf);
        if (arrayList.size() > 5) {
            arrayList.remove(0);
        }
        if (c52719PsB.A0B) {
            ArrayList arrayList2 = c52719PsB.A09;
            if (arrayList2.size() < 5) {
                arrayList2.add(lValueOf);
                if (arrayList2.size() >= 5) {
                    c52719PsB.A0B = false;
                    c52719PsB.A01 += (long) A00(arrayList2);
                    c52719PsB.A02 += AnonymousClass001.A07(AbstractC12100Xa.A0J(arrayList2));
                    arrayList2.clear();
                }
            }
        }
        if (list != null) {
            int i = c52719PsB.A00;
            if (i >= 0 && i != list.hashCode()) {
                c52719PsB.A07++;
                long j3 = c52719PsB.A06;
                if (j2 > j3) {
                    c52719PsB.A05 += j2 - j3;
                    c52719PsB.A08++;
                }
                long j4 = c52719PsB.A03;
                ArrayList arrayList3 = c52719PsB.A0A;
                c52719PsB.A03 = j4 + ((long) A00(arrayList3));
                c52719PsB.A04 += AnonymousClass001.A07(AbstractC12100Xa.A0J(arrayList3));
                c52719PsB.A0B = true;
            }
            iHashCode = list.hashCode();
        } else {
            iHashCode = -1;
        }
        c52719PsB.A00 = iHashCode;
        if (j2 > 10000) {
            c53904QiK.A0H.A00(C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, c53904QiK.A0G, null));
        }
        long j5 = c53904QiK.A0D;
        long j6 = j2 - j5;
        if (j2 >= c53904QiK.A01) {
            c53904QiK.A07 += j6;
            c53904QiK.A00++;
        } else {
            if (j2 < c53904QiK.A03) {
                if (j2 >= j5) {
                    c53904QiK.A0A += j6;
                    c53904QiK.A0C++;
                }
                if (j2 < c53904QiK.A0D) {
                    List list2 = c53904QiK.A0L;
                    if (list2.size() < 500) {
                        AbstractC50863Ofy.A1E(j6, list2);
                    }
                    AbstractC53801QbX.A02("RenderingStatistics", AbstractC10760Rg.A0n("mPlayerSessionId: ", c53904QiK.A0K, "doFrameRendered: adding stuckTime=%s, mOverallStuckTimeMs=%s, mStuckFramesCount=%s", ' '), Arrays.copyOf(new Object[]{Long.valueOf(j6), Long.valueOf(c53904QiK.A0A), Long.valueOf(c53904QiK.A0C)}, 3));
                    return;
                }
                return;
            }
            c53904QiK.A08 += j6;
            c53904QiK.A02++;
        }
        c53904QiK.A0E.A00(Long.valueOf(j));
        if (j2 < c53904QiK.A0D) {
        }
    }

    public final void A03(long j) {
        QSX qsx = this.A0J;
        long jA0K = qsx.A0K();
        long jA07 = jA0K <= 0 ? 35L : jA0K + AbstractC93734aB.A07(j);
        this.A0D = jA07;
        long jA0I = qsx.A0I();
        this.A03 = jA0I <= 0 ? 100L : jA0I + AbstractC93734aB.A07(j);
        long jA0H = qsx.A0H();
        this.A01 = jA0H <= 0 ? 200L : AbstractC93734aB.A07(j) + jA0H;
        this.A0I.A06 = jA07;
    }
}
