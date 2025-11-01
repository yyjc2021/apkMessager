package p000X;

import android.util.Pair;
import androidx.media3.common.Timeline;

/* renamed from: X.6NC */
/* loaded from: classes4.dex */
public final class C6NC extends AbstractC51022Oig {
    public C6ND A00;
    public C133086Nj A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final C6LS A05;
    public final C6LW A06;
    public final boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:19:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6NC(InterfaceC56006RuA interfaceC56006RuA, boolean z) {
        boolean z2;
        super(interfaceC56006RuA);
        if (z) {
            z2 = interfaceC56006RuA.BbI();
        }
        this.A07 = z2;
        this.A06 = new C6LW();
        this.A05 = new C6LS();
        Timeline timelineAt7 = interfaceC56006RuA.At7();
        if (timelineAt7 != null) {
            this.A00 = new C6ND(timelineAt7, null, null);
            this.A02 = true;
        } else {
            C6LV c6lvAyV = interfaceC56006RuA.AyV();
            Object obj = C6ND.A02;
            this.A00 = new C6ND(new Timeline(c6lvAyV) { // from class: X.6MW
                public final C6LV A00;

                {
                    this.A00 = c6lvAyV;
                }

                @Override // androidx.media3.common.Timeline
                public C6LS A0E(C6LS c6ls, int i, boolean z3) {
                    Integer num;
                    Object obj2 = null;
                    if (z3) {
                        num = 0;
                        obj2 = C6ND.A02;
                    } else {
                        num = null;
                    }
                    C6LT c6lt = C6LT.A01;
                    c6ls.A04 = num;
                    c6ls.A05 = obj2;
                    c6ls.A00 = 0;
                    c6ls.A01 = -9223372036854775807L;
                    c6ls.A02 = 0L;
                    c6ls.A03 = c6lt;
                    c6ls.A06 = true;
                    return c6ls;
                }

                @Override // androidx.media3.common.Timeline
                public C6LW A0F(C6LW c6lw, int i, long j) {
                    c6lw.A00(null, this.A00, C6LW.A0G, null, 0, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, 0L, -9223372036854775807L, 0L, false, true);
                    c6lw.A0E = true;
                    return c6lw;
                }
            }, C6LW.A0G, C6ND.A02);
        }
    }

    private void A00(long j) {
        C133086Nj c133086Nj = this.A01;
        int iA06 = this.A00.A06(c133086Nj.A05.A04);
        if (iA06 != -1) {
            long j2 = this.A00.A0E(this.A05, iA06, false).A01;
            if (j2 != -9223372036854775807L && j >= j2) {
                j = Math.max(0L, j2 - 1);
            }
            c133086Nj.A00 = j;
        }
    }

    @Override // p000X.AbstractC51021Oif, p000X.AbstractC51019Oid
    public void A0B() {
        this.A04 = false;
        this.A03 = false;
        super.A0B();
    }

    @Override // p000X.AbstractC51022Oig
    public C132726Lz A0G(C132726Lz c132726Lz) {
        Object obj = c132726Lz.A04;
        C6ND c6nd = this.A00;
        Object obj2 = C6ND.A02;
        Object obj3 = c6nd.A00;
        if (obj3 != null && obj3.equals(obj)) {
            obj = C6ND.A02;
        }
        return c132726Lz.A01(obj);
    }

    @Override // p000X.AbstractC51022Oig
    public void A0H() {
        if (this.A07) {
            return;
        }
        this.A03 = true;
        A0F(((AbstractC51022Oig) this).A00, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    @Override // p000X.AbstractC51022Oig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0I(Timeline timeline) {
        C132726Lz c132726LzA01;
        Object obj;
        Object obj2;
        if (this.A04) {
            C6ND c6nd = this.A00;
            this.A00 = new C6ND(timeline, c6nd.A01, c6nd.A00);
            C133086Nj c133086Nj = this.A01;
            if (c133086Nj != null) {
                A00(c133086Nj.A00);
            }
        } else {
            if (!timeline.A0D()) {
                C6LW c6lw = this.A06;
                timeline.A0F(c6lw, 0, 0L);
                long j = c6lw.A02;
                Object obj3 = c6lw.A0C;
                C133086Nj c133086Nj2 = this.A01;
                if (c133086Nj2 != null) {
                    long j2 = c133086Nj2.A04;
                    C6ND c6nd2 = this.A00;
                    Object obj4 = c133086Nj2.A05.A04;
                    C6LS c6ls = this.A05;
                    c6nd2.A0B(c6ls, obj4);
                    long j3 = c6ls.A02 + j2;
                    if (j3 == this.A00.A0F(c6lw, 0, 0L).A02) {
                        j3 = j;
                    }
                    Pair pairA09 = timeline.A09(this.A05, c6lw, 0, j3);
                    Object obj5 = pairA09.first;
                    long jLongValue = ((Number) pairA09.second).longValue();
                    if (this.A02) {
                        C6ND c6nd3 = this.A00;
                        obj3 = c6nd3.A01;
                        obj5 = c6nd3.A00;
                    }
                    this.A00 = new C6ND(timeline, obj3, obj5);
                    C133086Nj c133086Nj3 = this.A01;
                    if (c133086Nj3 != null) {
                        A00(jLongValue);
                        C132726Lz c132726Lz = c133086Nj3.A05;
                        Object obj6 = c132726Lz.A04;
                        if (this.A00.A00 != null && obj6.equals(C6ND.A02)) {
                            obj6 = this.A00.A00;
                        }
                        c132726LzA01 = c132726Lz.A01(obj6);
                    }
                }
                this.A02 = true;
                this.A04 = true;
                A0A(this.A00);
                if (c132726LzA01 == null) {
                    C133086Nj c133086Nj4 = this.A01;
                    AbstractC116205dI.A01(c133086Nj4);
                    c133086Nj4.A00(c132726LzA01);
                    return;
                }
                return;
            }
            if (this.A02) {
                C6ND c6nd4 = this.A00;
                obj = c6nd4.A01;
                obj2 = c6nd4.A00;
            } else {
                obj = C6LW.A0G;
                obj2 = C6ND.A02;
            }
            this.A00 = new C6ND(timeline, obj, obj2);
        }
        c132726LzA01 = null;
        this.A02 = true;
        this.A04 = true;
        A0A(this.A00);
        if (c132726LzA01 == null) {
        }
    }

    @Override // p000X.InterfaceC56006RuA
    /* renamed from: A0J */
    public C133086Nj ALM(C132726Lz c132726Lz, InterfaceC163387kN interfaceC163387kN, long j) {
        C133086Nj c133086Nj = new C133086Nj(c132726Lz, interfaceC163387kN, j);
        InterfaceC56006RuA interfaceC56006RuA = ((AbstractC51022Oig) this).A00;
        if (c133086Nj.A03 != null) {
            AbstractC116205dI.A06(false);
            throw C0RU.createAndThrow();
        }
        c133086Nj.A03 = interfaceC56006RuA;
        if (this.A04) {
            Object obj = c132726Lz.A04;
            C6ND c6nd = this.A00;
            Object obj2 = C6ND.A02;
            if (c6nd.A00 != null && obj.equals(C6ND.A02)) {
                obj = this.A00.A00;
            }
            c133086Nj.A00(c132726Lz.A01(obj));
        } else {
            this.A01 = c133086Nj;
            if (!this.A03) {
                this.A03 = true;
                A0F(interfaceC56006RuA, null);
                return c133086Nj;
            }
        }
        return c133086Nj;
    }

    @Override // p000X.AbstractC51021Oif, p000X.InterfaceC56006RuA
    public void Bjk() {
    }

    @Override // p000X.InterfaceC56006RuA
    public void Cmz(InterfaceC165217nY interfaceC165217nY) {
        C133086Nj c133086Nj = (C133086Nj) interfaceC165217nY;
        InterfaceC165217nY interfaceC165217nY2 = c133086Nj.A02;
        if (interfaceC165217nY2 != null) {
            InterfaceC56006RuA interfaceC56006RuA = c133086Nj.A03;
            if (interfaceC56006RuA == null) {
                AbstractC116205dI.A01(interfaceC56006RuA);
                throw C0RU.createAndThrow();
            }
            interfaceC56006RuA.Cmz(interfaceC165217nY2);
        }
        if (interfaceC165217nY == this.A01) {
            this.A01 = null;
        }
    }
}
