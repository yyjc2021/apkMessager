package p000X;

/* loaded from: classes10.dex */
public final class P1I extends C0JW {

    /* renamed from: $t */
    public final int f3109$t;
    public int A00;
    public long A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public P1I(int i) {
        this(0, 0L, 2);
        this.f3109$t = i;
        this.f3109$t = 2;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f3109$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof P1I)) {
                    return false;
                }
                P1I p1i = (P1I) obj;
                return p1i.f3109$t == 2 && this.A00 == p1i.A00 && this.A01 == p1i.A01;
            default:
                return super.equals(obj);
        }
        if (!(obj instanceof P1I)) {
            return false;
        }
        P1I p1i2 = (P1I) obj;
        return p1i2.f3109$t == i && this.A01 == p1i2.A01 && this.A00 == p1i2.A00;
    }

    public int hashCode() {
        int iA00;
        int iA002;
        switch (this.f3109$t) {
            case 0:
            case 1:
                iA00 = C18O.A00(this.A01) * 31;
                iA002 = this.A00;
                break;
            case 2:
                iA00 = this.A00 * 31;
                iA002 = C18O.A00(this.A01);
                break;
            default:
                return super.hashCode();
        }
        return iA00 + iA002;
    }

    public String toString() {
        return 2 - this.f3109$t != 0 ? super.toString() : AbstractC10760Rg.A0V("frameSamplingMismatchCount=", this.A00);
    }

    public P1I(int i, long j, int i2) {
        this.f3109$t = i2;
        this.A00 = i;
        this.A01 = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public P1I() {
        this(0, 0L, 2);
        this.f3109$t = 2;
    }
}
