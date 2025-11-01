package p000X;

/* loaded from: classes6.dex */
public final class BSO extends C0JW {

    /* renamed from: $t */
    public final int f1074$t;
    public String A00;
    public boolean A01;
    public boolean A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BSO(int i) {
        this(null, false, false, 1);
        this.f1074$t = i;
        if (i != 0) {
            this.f1074$t = 1;
        } else {
            this.f1074$t = 0;
            this(null, false, false, 0);
        }
    }

    public boolean equals(Object obj) {
        BSO bso;
        boolean z;
        boolean z2;
        switch (this.f1074$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BSO)) {
                    return false;
                }
                bso = (BSO) obj;
                if (bso.f1074$t != 0 || this.A01 != bso.A01) {
                    return false;
                }
                z = this.A02;
                z2 = bso.A02;
                break;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BSO)) {
                    return false;
                }
                bso = (BSO) obj;
                if (bso.f1074$t != 1 || this.A02 != bso.A02) {
                    return false;
                }
                z = this.A01;
                z2 = bso.A01;
                break;
                break;
            default:
                return super.equals(obj);
        }
        return z == z2 && C24750yX.areEqual(this.A00, bso.A00);
    }

    public int hashCode() {
        int iA06;
        boolean z;
        switch (this.f1074$t) {
            case 0:
                iA06 = AbstractC93734aB.A06(this.A01);
                z = this.A02;
                break;
            case 1:
                iA06 = AbstractC93734aB.A06(this.A02);
                z = this.A01;
                break;
            default:
                return super.hashCode();
        }
        return AbstractC56782gY.A01(iA06, z) + C18P.A05(this.A00);
    }

    public BSO(String str, boolean z, boolean z2, int i) {
        this.f1074$t = i;
        if (i != 0) {
            this.A02 = z;
            this.A01 = z2;
        } else {
            this.A01 = z;
            this.A02 = z2;
        }
        this.A00 = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BSO() {
        this(null, false, false, 1);
        this.f1074$t = 1;
    }
}
