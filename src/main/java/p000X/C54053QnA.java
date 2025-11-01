package p000X;

import android.util.Pair;
import androidx.media3.common.Timeline;

/* renamed from: X.QnA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54053QnA {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public C133056Ng A04;
    public C133056Ng A05;
    public C133056Ng A06;
    public Object A07;
    public boolean A08;
    public final C6LS A09 = new C6LS();
    public final C6LW A0A = new C6LW();

    public static C133046Nf A00(Timeline timeline, C133056Ng c133056Ng, C54053QnA c54053QnA, long j) {
        long j2;
        Object obj;
        int i;
        C133046Nf c133046Nf = c133056Ng.A02;
        boolean z = c133046Nf.A07;
        C132726Lz c132726Lz = c133046Nf.A04;
        if (z) {
            int iA06 = timeline.A06(c132726Lz.A04);
            C6LS c6ls = c54053QnA.A09;
            C6LW c6lw = c54053QnA.A0A;
            int iA05 = timeline.A05(c6ls, c6lw, iA06, c54053QnA.A01, c54053QnA.A08);
            if (iA05 == -1) {
                return null;
            }
            int i2 = timeline.A0E(c6ls, iA05, true).A00;
            Object obj2 = c6ls.A05;
            long j3 = c133046Nf.A04.A03;
            long jA07 = 0;
            if (timeline.A0F(c6lw, i2, 0L).A00 == iA05) {
                Pair pairA0A = timeline.A0A(c6ls, c6lw, i2, -9223372036854775807L, Math.max(0L, (c133056Ng.A00 + c133046Nf.A00) - j));
                if (pairA0A == null) {
                    return null;
                }
                obj2 = pairA0A.first;
                jA07 = AnonymousClass001.A07(pairA0A.second);
                C133056Ng c133056Ng2 = c133056Ng.A01;
                if (c133056Ng2 == null || !c133056Ng2.A09.equals(obj2)) {
                    j3 = c54053QnA.A02;
                    c54053QnA.A02 = 1 + j3;
                } else {
                    j3 = c133056Ng2.A02.A04.A03;
                }
            }
            timeline.A0B(c6ls, obj2);
            return A01(timeline, c54053QnA, new C132726Lz(obj2, -1, -1, -1, j3), jA07, jA07);
        }
        Object obj3 = c132726Lz.A04;
        C6LS c6ls2 = c54053QnA.A09;
        timeline.A0B(c6ls2, obj3);
        if (c132726Lz.A00()) {
            int i3 = c132726Lz.A00;
            C6LT c6lt = c6ls2.A03;
            int i4 = c6lt.A00(i3).A00;
            if (i4 == -1) {
                return null;
            }
            int i5 = c132726Lz.A01;
            C6LU c6luA00 = c6lt.A00(i3);
            do {
                i5++;
                int[] iArr = c6luA00.A01;
                if (i5 >= iArr.length || (i = iArr[i5]) == 0) {
                    break;
                }
            } while (i != 1);
            if (i5 < i4) {
                C6LU c6luA002 = c6lt.A00(i3);
                if (c6luA002.A00 == -1 || c6luA002.A01[i5] == 0) {
                    return null;
                }
                return c54053QnA.A02(timeline, c132726Lz.A04, i3, i5, c133046Nf.A02, c132726Lz.A03);
            }
            obj = c132726Lz.A04;
            j2 = c133046Nf.A02;
        } else {
            j2 = c133046Nf.A01;
            if (j2 == Long.MIN_VALUE) {
                return null;
            }
            obj = c132726Lz.A04;
        }
        return c54053QnA.A03(timeline, obj, j2, c132726Lz.A03);
    }

    public static C133046Nf A01(Timeline timeline, C54053QnA c54053QnA, C132726Lz c132726Lz, long j, long j2) {
        Object obj = c132726Lz.A04;
        C6LS c6ls = c54053QnA.A09;
        timeline.A0B(c6ls, obj);
        if (!c132726Lz.A00()) {
            return c54053QnA.A03(timeline, obj, j2, c132726Lz.A03);
        }
        int i = c132726Lz.A00;
        int i2 = c132726Lz.A01;
        C6LU c6luA00 = c6ls.A03.A00(i);
        if (c6luA00.A00 == -1 || c6luA00.A01[i2] == 0) {
            return null;
        }
        return c54053QnA.A02(timeline, obj, i, i2, j, c132726Lz.A03);
    }

    private C133046Nf A02(Timeline timeline, Object obj, int i, int i2, long j, long j2) {
        C132726Lz c132726Lz = new C132726Lz(obj, i, i2, -1, j2);
        Object obj2 = c132726Lz.A04;
        C6LS c6ls = this.A09;
        timeline.A0B(c6ls, obj2);
        return new C133046Nf(c132726Lz, 0L, Long.MIN_VALUE, j, timeline.A0B(c6ls, obj2).A01(c132726Lz.A00, c132726Lz.A01), A05(timeline, c132726Lz));
    }

    private C133046Nf A03(Timeline timeline, Object obj, long j, long j2) {
        C132726Lz c132726Lz = new C132726Lz(obj, -1, -1, -1, j2);
        Object obj2 = c132726Lz.A04;
        C6LS c6ls = this.A09;
        timeline.A0B(c6ls, obj2);
        timeline.A0B(c6ls, obj2);
        return new C133046Nf(c132726Lz, j, Long.MIN_VALUE, -9223372036854775807L, c6ls.A01, A05(timeline, c132726Lz));
    }

    public static boolean A04(Timeline timeline, C54053QnA c54053QnA) {
        C133056Ng c133056Ng;
        C133056Ng c133056Ng2 = c54053QnA.A05;
        if (c133056Ng2 == null) {
            c133056Ng2 = c54053QnA.A04;
        }
        if (c133056Ng2 == null) {
            return true;
        }
        int iA06 = timeline.A06(c133056Ng2.A09);
        while (true) {
            iA06 = timeline.A05(c54053QnA.A09, c54053QnA.A0A, iA06, c54053QnA.A01, c54053QnA.A08);
            while (true) {
                c133056Ng = c133056Ng2.A01;
                if (c133056Ng == null || c133056Ng2.A02.A07) {
                    break;
                }
                c133056Ng2 = c133056Ng;
            }
            if (iA06 == -1 || c133056Ng == null || timeline.A06(c133056Ng.A09) != iA06) {
                break;
            }
            c133056Ng2 = c133056Ng;
        }
        boolean zA0A = c54053QnA.A0A(c133056Ng2);
        c133056Ng2.A02 = c54053QnA.A07(timeline, c133056Ng2.A02);
        return !zA0A || c54053QnA.A05 == null;
    }

    private boolean A05(Timeline timeline, C132726Lz c132726Lz) {
        int iA06 = timeline.A06(c132726Lz.A04);
        C6LS c6ls = this.A09;
        int i = timeline.A0E(c6ls, iA06, false).A00;
        C6LW c6lw = this.A0A;
        return !AbstractC93744aC.A0B(c6lw, timeline, i).A0D && timeline.A05(c6ls, c6lw, iA06, this.A01, this.A08) == -1;
    }

    public C133056Ng A06() {
        C133056Ng c133056Ng = this.A05;
        if (c133056Ng == null) {
            C133056Ng c133056Ng2 = this.A04;
            this.A05 = c133056Ng2;
            this.A06 = c133056Ng2;
            return c133056Ng2;
        }
        if (c133056Ng == this.A06) {
            this.A06 = c133056Ng.A01;
        }
        c133056Ng.A05();
        C133056Ng c133056Ng3 = this.A05.A01;
        this.A05 = c133056Ng3;
        int i = this.A00 - 1;
        this.A00 = i;
        if (i == 0) {
            this.A04 = null;
        }
        return c133056Ng3;
    }

    public C133046Nf A07(Timeline timeline, C133046Nf c133046Nf) {
        long j = c133046Nf.A01;
        C132726Lz c132726Lz = c133046Nf.A04;
        Object obj = c132726Lz.A04;
        C6LS c6ls = this.A09;
        timeline.A0B(c6ls, obj);
        boolean zA05 = A05(timeline, c132726Lz);
        timeline.A0B(c6ls, obj);
        return new C133046Nf(c132726Lz, c133046Nf.A03, j, c133046Nf.A02, c132726Lz.A00() ? c6ls.A01(c132726Lz.A00, c132726Lz.A01) : j == Long.MIN_VALUE ? c6ls.A01 : j, zA05);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x004a -> B:14:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p000X.C132726Lz A08(androidx.media3.common.Timeline r12, java.lang.Object r13) {
        /*
            r11 = this;
            X.6LS r2 = r11.A09
            r5 = r13
            X.6LS r0 = r12.A0B(r2, r13)
            int r4 = r0.A00
            java.lang.Object r0 = r11.A07
            r6 = -1
            if (r0 == 0) goto L2a
            int r1 = r12.A06(r0)
            if (r1 == r6) goto L2a
            r0 = 0
            X.6LS r0 = r12.A0E(r2, r1, r0)
            int r0 = r0.A00
            if (r0 != r4) goto L2a
            long r9 = r11.A03
        L1f:
            r12.A0B(r2, r13)
            X.6Lz r4 = new X.6Lz
            r7 = r6
            r8 = r6
            r4.<init>(r5, r6, r7, r8, r9)
            return r4
        L2a:
            X.6Ng r3 = r11.A05
            if (r3 != 0) goto L42
            X.6Ng r3 = r11.A04
        L30:
            if (r3 != 0) goto L42
            X.6Ng r3 = r11.A05
            if (r3 != 0) goto L4d
            X.6Ng r3 = r11.A04
        L38:
            if (r3 != 0) goto L4d
            long r9 = r11.A02
            r0 = 1
            long r0 = r0 + r9
            r11.A02 = r0
            goto L1f
        L42:
            java.lang.Object r0 = r3.A09
            boolean r0 = r0.equals(r13)
            if (r0 != 0) goto L5e
            X.6Ng r3 = r3.A01
            goto L30
        L4d:
            java.lang.Object r0 = r3.A09
            int r1 = r12.A06(r0)
            if (r1 == r6) goto L65
            r0 = 0
            X.6LS r0 = r12.A0E(r2, r1, r0)
            int r0 = r0.A00
            if (r0 != r4) goto L65
        L5e:
            X.6Nf r0 = r3.A02
            X.6Lz r0 = r0.A04
            long r9 = r0.A03
            goto L1f
        L65:
            X.6Ng r3 = r3.A01
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C54053QnA.A08(androidx.media3.common.Timeline, java.lang.Object):X.6Lz");
    }

    public void A09(boolean z) {
        C133056Ng c133056Ng = this.A05;
        if (c133056Ng == null) {
            c133056Ng = this.A04;
        }
        if (c133056Ng != null) {
            this.A07 = z ? c133056Ng.A09 : null;
            this.A03 = c133056Ng.A02.A04.A03;
            c133056Ng.A05();
            A0A(c133056Ng);
        } else if (!z) {
            this.A07 = null;
        }
        this.A05 = null;
        this.A04 = null;
        this.A06 = null;
        this.A00 = 0;
    }

    public boolean A0A(C133056Ng c133056Ng) {
        boolean z = false;
        AbstractC116205dI.A06(AnonymousClass001.A1S(c133056Ng));
        this.A04 = c133056Ng;
        while (c133056Ng.A01 != null) {
            c133056Ng = c133056Ng.A01;
            if (c133056Ng == this.A06) {
                this.A06 = this.A05;
                z = true;
            }
            c133056Ng.A05();
            this.A00--;
        }
        this.A04.A09(null);
        return z;
    }
}
