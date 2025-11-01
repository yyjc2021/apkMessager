package p000X;

import android.util.Pair;
import androidx.media3.common.Timeline;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6MB */
/* loaded from: classes4.dex */
public final class C6MB {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public C133056Ng A04;
    public C133056Ng A05;
    public C133056Ng A06;
    public Object A07;
    public boolean A08;
    public final int A09;
    public final InterfaceC165137nQ A0B;
    public final InterfaceC165097nK A0D;
    public final C6LS A0A = new C6LS();
    public final C6LW A0C = new C6LW();

    public C6MB(InterfaceC165097nK interfaceC165097nK, InterfaceC165137nQ interfaceC165137nQ) {
        this.A0B = interfaceC165137nQ;
        this.A0D = interfaceC165097nK;
        int iA00 = AbstractC116625dy.A00(EnumC116635dz.A03);
        this.A09 = iA00 >= 0 ? Math.min(iA00, 100) : 100;
    }

    public static C133046Nf A00(Timeline timeline, C133056Ng c133056Ng, C6MB c6mb, long j) {
        int i;
        long j2;
        C133046Nf c133046Nf = c133056Ng.A02;
        long j3 = c133056Ng.A00;
        long j4 = c133046Nf.A00;
        long j5 = (j3 + j4) - j;
        if (!c133046Nf.A07) {
            C132726Lz c132726Lz = c133046Nf.A04;
            Object obj = c132726Lz.A04;
            C6LS c6ls = c6mb.A0A;
            timeline.A0B(c6ls, obj);
            if (!c132726Lz.A00()) {
                int i2 = c132726Lz.A02;
                int iA00 = c6ls.A00(i2);
                if (iA00 != c6ls.A03.A00(i2).A00) {
                    return c6mb.A02(timeline, obj, i2, iA00, j4, c132726Lz.A03);
                }
                timeline.A0B(c6ls, obj);
                return c6mb.A03(timeline, obj, 0L, j4, c132726Lz.A03);
            }
            int i3 = c132726Lz.A00;
            C6LT c6lt = c6ls.A03;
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
                return c6mb.A02(timeline, obj, i3, i5, c133046Nf.A02, c132726Lz.A03);
            }
            long jA07 = c133046Nf.A02;
            if (jA07 == -9223372036854775807L) {
                Pair pairA0A = timeline.A0A(c6ls, c6mb.A0C, c6ls.A00, -9223372036854775807L, Math.max(0L, j5));
                if (pairA0A == null) {
                    return null;
                }
                jA07 = AnonymousClass001.A07(pairA0A.second);
            }
            timeline.A0B(c6ls, obj);
            return c6mb.A03(timeline, obj, Math.max(0L, jA07), jA07, c132726Lz.A03);
        }
        C132726Lz c132726Lz2 = c133046Nf.A04;
        Object obj2 = c132726Lz2.A04;
        int iA06 = timeline.A06(obj2);
        C6LS c6ls2 = c6mb.A0A;
        C6LW c6lw = c6mb.A0C;
        int iA05 = timeline.A05(c6ls2, c6lw, iA06, c6mb.A01, c6mb.A08);
        if (iA05 == -1) {
            return null;
        }
        int i6 = timeline.A0E(c6ls2, iA05, true).A00;
        Object obj3 = c6ls2.A05;
        AbstractC116205dI.A01(obj3);
        long j6 = c132726Lz2.A03;
        long jA072 = 0;
        if (timeline.A0F(c6lw, i6, 0L).A00 == iA05) {
            Pair pairA0A2 = timeline.A0A(c6ls2, c6lw, i6, -9223372036854775807L, Math.max(0L, j5));
            if (pairA0A2 == null) {
                return null;
            }
            obj3 = pairA0A2.first;
            jA072 = AnonymousClass001.A07(pairA0A2.second);
            C133056Ng c133056Ng2 = c133056Ng.A01;
            if (c133056Ng2 == null || !c133056Ng2.A09.equals(obj3)) {
                j6 = c6mb.A02;
                c6mb.A02 = 1 + j6;
            } else {
                j6 = c133056Ng2.A02.A04.A03;
            }
            j2 = -9223372036854775807L;
        } else {
            j2 = 0;
        }
        timeline.A0B(c6ls2, obj3);
        timeline.A0F(c6lw, c6ls2.A00, 0L);
        timeline.A06(obj3);
        timeline.A0B(c6ls2, obj3);
        C132726Lz c132726Lz3 = new C132726Lz(obj3, -1, -1, -1, j6);
        if (j2 != -9223372036854775807L && c133046Nf.A02 != -9223372036854775807L) {
            timeline.A0B(c6ls2, obj2);
        }
        return A01(timeline, c6mb, c132726Lz3, j2, jA072);
    }

    public static C133046Nf A01(Timeline timeline, C6MB c6mb, C132726Lz c132726Lz, long j, long j2) {
        Object obj = c132726Lz.A04;
        timeline.A0B(c6mb.A0A, obj);
        return c132726Lz.A00() ? c6mb.A02(timeline, obj, c132726Lz.A00, c132726Lz.A01, j, c132726Lz.A03) : c6mb.A03(timeline, obj, j2, j, c132726Lz.A03);
    }

    private C133046Nf A02(Timeline timeline, Object obj, int i, int i2, long j, long j2) {
        C132726Lz c132726Lz = new C132726Lz(obj, i, i2, -1, j2);
        long jA01 = timeline.A0B(this.A0A, c132726Lz.A04).A01(c132726Lz.A00, c132726Lz.A01);
        return new C133046Nf(c132726Lz, (jA01 == -9223372036854775807L || 0 < jA01) ? 0L : Math.max(0L, jA01 - 1), j, -9223372036854775807L, jA01, false, false, false, false);
    }

    private C133046Nf A03(Timeline timeline, Object obj, long j, long j2, long j3) {
        long jMax = j;
        C6LS c6ls = this.A0A;
        timeline.A0B(c6ls, obj);
        C132726Lz c132726Lz = new C132726Lz(obj, -1, -1, -1, j3);
        boolean z = !c132726Lz.A00();
        boolean zA06 = A06(timeline, c132726Lz);
        boolean zA07 = A07(timeline, c132726Lz, z);
        long j4 = c6ls.A01;
        if (j4 != -9223372036854775807L && j >= j4) {
            jMax = Math.max(0L, j4 - 1);
        }
        return new C133046Nf(c132726Lz, jMax, j2, -9223372036854775807L, j4, false, z, zA06, zA07);
    }

    public static void A04(final C6MB c6mb) {
        final ImmutableList.Builder builder = ImmutableList.builder();
        for (C133056Ng c133056Ng = c6mb.A05; c133056Ng != null; c133056Ng = c133056Ng.A01) {
            builder.add((Object) c133056Ng.A02.A04);
        }
        C133056Ng c133056Ng2 = c6mb.A06;
        final C132726Lz c132726Lz = c133056Ng2 == null ? null : c133056Ng2.A02.A04;
        ((C6LR) c6mb.A0D).A00.post(new Runnable() { // from class: X.6Nx
            public static final String __redex_internal_original_name = "MediaPeriodQueue2$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C6MB c6mb2 = this.A00;
                ImmutableList.Builder builder2 = builder;
                c6mb2.A0B.DIU(c132726Lz, builder2.build());
            }
        });
    }

    public static boolean A05(Timeline timeline, C6MB c6mb) {
        C133056Ng c133056Ng;
        C133056Ng c133056Ng2 = c6mb.A05;
        if (c133056Ng2 == null) {
            return true;
        }
        int iA06 = timeline.A06(c133056Ng2.A09);
        while (true) {
            iA06 = timeline.A05(c6mb.A0A, c6mb.A0C, iA06, c6mb.A01, c6mb.A08);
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
        boolean zA0C = c6mb.A0C(c133056Ng2);
        c133056Ng2.A02 = c6mb.A09(timeline, c133056Ng2.A02);
        return !zA0C;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06(Timeline timeline, C132726Lz c132726Lz) {
        boolean z;
        if (!c132726Lz.A00()) {
            z = c132726Lz.A02 == -1;
        }
        if (!z) {
            return false;
        }
        Object obj = c132726Lz.A04;
        return timeline.A0F(this.A0C, timeline.A0B(this.A0A, obj).A00, 0L).A01 == timeline.A06(obj);
    }

    private boolean A07(Timeline timeline, C132726Lz c132726Lz, boolean z) {
        int iA06 = timeline.A06(c132726Lz.A04);
        C6LS c6ls = this.A0A;
        int i = timeline.A0E(c6ls, iA06, false).A00;
        C6LW c6lw = this.A0C;
        return !timeline.A0F(c6lw, i, 0L).A0D && timeline.A05(c6ls, c6lw, iA06, this.A01, this.A08) == -1 && z;
    }

    public C133056Ng A08() {
        C133056Ng c133056Ng = this.A05;
        if (c133056Ng == null) {
            return null;
        }
        if (c133056Ng == this.A06) {
            this.A06 = c133056Ng.A01;
        }
        c133056Ng.A05();
        int i = this.A00 - 1;
        this.A00 = i;
        if (i == 0) {
            this.A04 = null;
            C133056Ng c133056Ng2 = this.A05;
            this.A07 = c133056Ng2.A09;
            this.A03 = c133056Ng2.A02.A04.A03;
        }
        this.A05 = this.A05.A01;
        A04(this);
        return this.A05;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C133046Nf A09(Timeline timeline, C133046Nf c133046Nf) {
        boolean z;
        long j;
        long jA01;
        C132726Lz c132726Lz = c133046Nf.A04;
        boolean zA00 = c132726Lz.A00();
        if (!zA00) {
            z = c132726Lz.A02 == -1;
        }
        boolean zA06 = A06(timeline, c132726Lz);
        boolean zA07 = A07(timeline, c132726Lz, z);
        Object obj = c132726Lz.A04;
        C6LS c6ls = this.A0A;
        timeline.A0B(c6ls, obj);
        if (zA00 || c132726Lz.A02 == -1) {
            j = -9223372036854775807L;
            jA01 = zA00 ? c6ls.A01(c132726Lz.A00, c132726Lz.A01) : c6ls.A01;
        } else {
            j = 0;
            jA01 = 0;
        }
        return new C133046Nf(c132726Lz, c133046Nf.A03, c133046Nf.A02, j, jA01, false, z, zA06, zA07);
    }

    public C132726Lz A0A(Timeline timeline, Object obj) {
        long j;
        int iA06;
        C6LS c6ls = this.A0A;
        int i = timeline.A0B(c6ls, obj).A00;
        Object obj2 = this.A07;
        if (obj2 == null || (iA06 = timeline.A06(obj2)) == -1 || timeline.A0E(c6ls, iA06, false).A00 != i) {
            C133056Ng c133056Ng = this.A05;
            while (true) {
                if (c133056Ng == null) {
                    c133056Ng = this.A05;
                    while (c133056Ng != null) {
                        int iA062 = timeline.A06(c133056Ng.A09);
                        if (iA062 == -1 || timeline.A0E(c6ls, iA062, false).A00 != i) {
                            c133056Ng = c133056Ng.A01;
                        }
                    }
                    j = this.A02;
                    this.A02 = 1 + j;
                    if (this.A05 == null) {
                        this.A07 = obj;
                        this.A03 = j;
                    }
                } else {
                    if (c133056Ng.A09.equals(obj)) {
                        break;
                    }
                    c133056Ng = c133056Ng.A01;
                }
            }
            j = c133056Ng.A02.A04.A03;
        } else {
            j = this.A03;
        }
        timeline.A0B(c6ls, obj);
        int i2 = c6ls.A00;
        C6LW c6lw = this.A0C;
        timeline.A0F(c6lw, i2, 0L);
        for (int iA063 = timeline.A06(obj); iA063 >= c6lw.A00; iA063--) {
            timeline.A0E(c6ls, iA063, true);
        }
        timeline.A0B(c6ls, obj);
        timeline.A0F(c6lw, c6ls.A00, 0L);
        timeline.A06(obj);
        timeline.A0B(c6ls, obj);
        return new C132726Lz(obj, -1, -1, -1, j);
    }

    public void A0B() {
        if (this.A00 != 0) {
            C133056Ng c133056Ng = this.A05;
            if (c133056Ng == null) {
                AbstractC116205dI.A02(c133056Ng);
                throw C0RU.createAndThrow();
            }
            this.A07 = c133056Ng.A09;
            this.A03 = c133056Ng.A02.A04.A03;
            do {
                c133056Ng.A05();
                c133056Ng = c133056Ng.A01;
            } while (c133056Ng != null);
            this.A05 = null;
            this.A04 = null;
            this.A06 = null;
            this.A00 = 0;
            A04(this);
        }
    }

    public boolean A0C(C133056Ng c133056Ng) {
        boolean z = false;
        AbstractC116205dI.A06(AnonymousClass001.A1S(c133056Ng));
        if (!c133056Ng.equals(this.A04)) {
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
            A04(this);
        }
        return z;
    }
}
