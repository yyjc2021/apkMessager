package p000X;

/* renamed from: X.EsJ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31767EsJ extends C0JW {

    /* renamed from: $t */
    public final int f1727$t;
    public final double A00;
    public final double A01;
    public final int A02;
    public final long A03;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C31767EsJ(int i) {
        this(0.0d, 0.0d, 0, 0, 0L);
        this.f1727$t = i;
        this.f1727$t = 0;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f1727$t) {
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
            default:
                return super.equals(obj);
        }
        if (!(obj instanceof C31767EsJ)) {
            return false;
        }
        C31767EsJ c31767EsJ = (C31767EsJ) obj;
        return c31767EsJ.f1727$t == i && this.A03 == c31767EsJ.A03 && Double.compare(this.A01, c31767EsJ.A01) == 0 && Double.compare(this.A00, c31767EsJ.A00) == 0 && this.A02 == c31767EsJ.A02;
    }

    public int hashCode() {
        switch (this.f1727$t) {
            case 0:
            case 1:
                return ((((AbstractC22358AkJ.A03(this.A03) + AbstractC123145qx.A00(this.A01)) * 31) + AbstractC123145qx.A00(this.A00)) * 31) + this.A02;
            default:
                return super.hashCode();
        }
    }

    public C31767EsJ(double d, double d2, int i, int i2, long j) {
        this.f1727$t = i2;
        this.A03 = j;
        this.A01 = d;
        this.A00 = d2;
        this.A02 = i;
    }
}
