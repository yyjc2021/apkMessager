package p000X;

/* renamed from: X.Lqg */
/* loaded from: classes9.dex */
public final class C46114Lqg extends C0JW {

    /* renamed from: $t */
    public final int f2761$t;
    public long A00;
    public String A01;
    public boolean A02;

    public C46114Lqg(int i) {
        this.f2761$t = i;
        this.f2761$t = 0;
        this.f2761$t = 0;
        this.A01 = null;
        this.A02 = false;
        this.A00 = 0L;
    }

    public boolean equals(Object obj) {
        switch (this.f2761$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C46114Lqg)) {
                    return false;
                }
                C46114Lqg c46114Lqg = (C46114Lqg) obj;
                return c46114Lqg.f2761$t == 0 && C24750yX.areEqual(this.A01, c46114Lqg.A01) && this.A02 == c46114Lqg.A02 && this.A00 == c46114Lqg.A00;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C46114Lqg)) {
                    return false;
                }
                C46114Lqg c46114Lqg2 = (C46114Lqg) obj;
                return c46114Lqg2.f2761$t == 1 && C24750yX.areEqual(this.A01, c46114Lqg2.A01) && this.A00 == c46114Lqg2.A00 && this.A02 == c46114Lqg2.A02;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA00;
        int iA02;
        switch (this.f2761$t) {
            case 0:
                iA00 = AbstractC56782gY.A01(C18P.A05(this.A01) * 31, this.A02);
                iA02 = C18O.A00(this.A00);
                break;
            case 1:
                iA00 = AbstractC22364AkP.A00(this.A00, AbstractC93734aB.A03(this.A01));
                iA02 = AbstractC56782gY.A02(this.A02);
                break;
            default:
                return super.hashCode();
        }
        return iA00 + iA02;
    }

    public C46114Lqg(long j, String str, boolean z) {
        this.f2761$t = 1;
        this.A01 = str;
        this.A00 = j;
        this.A02 = z;
    }

    public C46114Lqg() {
        this.f2761$t = 0;
        this.f2761$t = 0;
        this.A01 = null;
        this.A02 = false;
        this.A00 = 0L;
    }
}
