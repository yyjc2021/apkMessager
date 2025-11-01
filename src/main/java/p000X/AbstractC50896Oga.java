package p000X;

import android.os.SystemClock;

/* renamed from: X.Oga */
/* loaded from: classes10.dex */
public abstract class AbstractC50896Oga implements InterfaceC56110RwA, InterfaceC55898Rs0 {
    public int A00;
    public int A01;
    public long A02;
    public long A04;
    public InterfaceC111315Jt A05;
    public C6M5 A06;
    public boolean A08;
    public C132756Mc[] A09;
    public C132636Lq A0A;
    public InterfaceC133076Ni A0B;
    public boolean A0C;
    public final int A0F;
    public Integer A07 = C0RG.A00;
    public final C6KH A0D = new C6KH();
    public long A03 = Long.MIN_VALUE;
    public final boolean A0E = AbstractC116625dy.A02(EnumC116615dx.A0Q);

    public AbstractC50896Oga(int i) {
        this.A0F = i;
    }

    public static long A0I(int i, long j) {
        if (i > 0) {
            return SystemClock.elapsedRealtime() + j;
        }
        return -9223372036854775807L;
    }

    public static long A0J(C132756Mc c132756Mc, QNU qnu, long j) {
        return Math.max(j, qnu.A00 + Math.max(0L, ((qnu.A01 - 529) * 1000000) / c132756Mc.A0L));
    }

    public static Ot0 A0K(C132756Mc c132756Mc, AbstractC50896Oga abstractC50896Oga, Throwable th, int i) {
        return abstractC50896Oga.A0Z(c132756Mc, th, i, false);
    }

    public int A0X(long j) {
        InterfaceC133076Ni interfaceC133076Ni = this.A0B;
        if (interfaceC133076Ni != null) {
            return interfaceC133076Ni.DB4(j - this.A04);
        }
        AbstractC116205dI.A01(interfaceC133076Ni);
        throw C0RU.createAndThrow();
    }

    public final int A0Y(C6KI c6ki, C6KH c6kh, int i) {
        InterfaceC133076Ni interfaceC133076Ni = this.A0B;
        if (interfaceC133076Ni != null) {
            int iCks = interfaceC133076Ni.Cks(c6ki, c6kh, i);
            if (iCks == -4) {
                if (c6ki.A00(4)) {
                    this.A03 = Long.MIN_VALUE;
                    return this.A08 ? -4 : -3;
                }
                long j = c6ki.A00 + this.A04;
                c6ki.A00 = j;
                this.A03 = Math.max(this.A03, j);
                return iCks;
            }
            if (iCks != -5) {
                return iCks;
            }
            C132756Mc c132756Mc = c6kh.A00;
            if (c132756Mc != null) {
                long j2 = c132756Mc.A0R;
                if (j2 == Long.MAX_VALUE) {
                    return iCks;
                }
                C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756Mc);
                c133136NoA0N.A0P = j2 + this.A04;
                c6kh.A00 = AbstractC50863Ofy.A0O(c133136NoA0N);
                return iCks;
            }
            AbstractC116205dI.A01(c132756Mc);
        } else {
            AbstractC116205dI.A01(interfaceC133076Ni);
        }
        throw C0RU.createAndThrow();
    }

    public final Ot0 A0Z(C132756Mc c132756Mc, Throwable th, int i, boolean z) {
        int iDED;
        if (c132756Mc == null || this.A0C) {
            iDED = 4;
        } else {
            this.A0C = true;
            try {
                iDED = DED(c132756Mc) & 7;
            } catch (Ot0 unused) {
            } finally {
                this.A0C = false;
            }
        }
        return Ot0.A00(c132756Mc, getName(), th, this.A00, iDED, i, z);
    }

    public final C132636Lq A0a() {
        C132636Lq c132636Lq = this.A0A;
        if (c132636Lq != null) {
            return c132636Lq;
        }
        AbstractC116205dI.A01(c132636Lq);
        throw C0RU.createAndThrow();
    }

    public void A0b() {
    }

    public void A0c() {
    }

    public final boolean A0d() {
        if (BRm()) {
            return this.A08;
        }
        InterfaceC133076Ni interfaceC133076Ni = this.A0B;
        AbstractC116205dI.A01(interfaceC133076Ni);
        return interfaceC133076Ni.BaO();
    }

    public void A0e() {
    }

    public abstract void A0f();

    public abstract void A0g(long j, boolean z);

    public void A0h(boolean z, boolean z2) {
    }

    public abstract void A0i(C132756Mc[] c132756McArr, long j, long j2);

    @Override // p000X.InterfaceC56110RwA
    public final void AQM(C132636Lq c132636Lq, C132726Lz c132726Lz, InterfaceC133076Ni interfaceC133076Ni, C132756Mc[] c132756McArr, long j, long j2, long j3, boolean z, boolean z2) {
        AbstractC116205dI.A06(AnonymousClass001.A1O(this.A01));
        this.A0A = c132636Lq;
        this.A01 = 1;
        A0h(z, z2);
        CqI(c132726Lz, interfaceC133076Ni, c132756McArr, j2, j3);
        boolean z3 = this.A0E;
        this.A08 = false;
        if (z3) {
            this.A02 = j2;
            this.A03 = j2;
            A0g(j2, z);
        } else {
            this.A02 = j;
            this.A03 = j;
            A0g(j, z);
        }
    }

    @Override // p000X.InterfaceC56110RwA
    public final InterfaceC55898Rs0 Ae0() {
        return this;
    }

    @Override // p000X.InterfaceC56110RwA
    public /* synthetic */ long Akr(long j, long j2) {
        return 10000L;
    }

    @Override // p000X.InterfaceC56110RwA
    public InterfaceC164067lW AyN() {
        if (this instanceof C51153Ol5) {
            return (C51153Ol5) this;
        }
        if (this instanceof AbstractC51448OtV) {
            return (AbstractC51448OtV) this;
        }
        return null;
    }

    @Override // p000X.InterfaceC56110RwA
    public final long B8t() {
        return this.A03;
    }

    @Override // p000X.InterfaceC56110RwA
    public final int BFJ() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56110RwA
    public final InterfaceC133076Ni BG3() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC56110RwA, p000X.InterfaceC55898Rs0
    public final int BKj() {
        return this.A0F;
    }

    @Override // p000X.InterfaceC55597RlK
    public void BQT(int i, Object obj) {
    }

    @Override // p000X.InterfaceC56110RwA
    public final boolean BRm() {
        return this.A03 == Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC56110RwA
    public final void BTW(InterfaceC111315Jt interfaceC111315Jt, C6M5 c6m5, int i) {
        this.A00 = i;
        this.A06 = c6m5;
        this.A05 = interfaceC111315Jt;
    }

    @Override // p000X.InterfaceC56110RwA
    public final boolean BWF() {
        return this.A08;
    }

    @Override // p000X.InterfaceC56110RwA
    public final void Bjl() {
        InterfaceC133076Ni interfaceC133076Ni = this.A0B;
        if (interfaceC133076Ni != null) {
            interfaceC133076Ni.Bji();
        } else {
            AbstractC116205dI.A01(interfaceC133076Ni);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC56110RwA
    public final void CqI(C132726Lz c132726Lz, InterfaceC133076Ni interfaceC133076Ni, C132756Mc[] c132756McArr, long j, long j2) {
        boolean z = !this.A08;
        if (!z) {
            AbstractC116205dI.A06(z);
            throw C0RU.createAndThrow();
        }
        this.A0B = interfaceC133076Ni;
        if (this.A03 == Long.MIN_VALUE) {
            this.A03 = j;
        }
        this.A09 = c132756McArr;
        this.A04 = j2;
        A0i(c132756McArr, j, j2);
    }

    @Override // p000X.InterfaceC56110RwA
    public final void Cs3(long j) {
        this.A08 = false;
        this.A02 = j;
        this.A03 = j;
        A0g(j, false);
    }

    @Override // p000X.InterfaceC56110RwA
    public final void Cy0() {
        this.A08 = true;
    }

    @Override // p000X.InterfaceC56110RwA
    public /* synthetic */ void D30(float f, float f2) {
    }

    @Override // p000X.InterfaceC55898Rs0
    public int DEI() {
        return ((this instanceof AbstractC50901Ogf) || (this instanceof AbstractC51152Ol3) || (this instanceof AbstractC51441OtO)) ? 8 : 0;
    }

    @Override // p000X.InterfaceC56110RwA
    public final void disable() {
        if (this.A01 != 1) {
            AbstractC116205dI.A06(false);
            throw C0RU.createAndThrow();
        }
        C6KH c6kh = this.A0D;
        c6kh.A01 = null;
        c6kh.A00 = null;
        this.A01 = 0;
        this.A0B = null;
        this.A09 = null;
        this.A08 = false;
        A0f();
    }

    @Override // p000X.InterfaceC56110RwA
    public final void reset() {
        if (this.A01 != 0) {
            AbstractC116205dI.A06(false);
            throw C0RU.createAndThrow();
        }
        C6KH c6kh = this.A0D;
        c6kh.A01 = null;
        c6kh.A00 = null;
        A0e();
    }

    @Override // p000X.InterfaceC56110RwA
    public final void start() {
        if (this.A01 != 1) {
            AbstractC116205dI.A06(false);
            throw C0RU.createAndThrow();
        }
        this.A01 = 2;
        A0b();
    }

    @Override // p000X.InterfaceC56110RwA
    public final void stop() {
        if (this.A01 != 2) {
            AbstractC116205dI.A06(false);
            throw C0RU.createAndThrow();
        }
        this.A01 = 1;
        A0c();
    }
}
