package p000X;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class BSN extends C0JW {

    /* renamed from: $t */
    public final int f1073$t;
    public int A00;
    public boolean A01;
    public final Object A02;

    public BSN(int i) {
        this.f1073$t = i;
        this.f1073$t = 0;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.f1073$t = 0;
        this.A02 = arrayListA0t;
        this.A00 = 0;
        this.A01 = false;
    }

    public boolean equals(Object obj) {
        switch (this.f1073$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BSN)) {
                    return false;
                }
                BSN bsn = (BSN) obj;
                return bsn.f1073$t == 0 && C24750yX.areEqual(this.A02, bsn.A02) && this.A00 == bsn.A00 && this.A01 == bsn.A01;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BSN)) {
                    return false;
                }
                BSN bsn2 = (BSN) obj;
                return bsn2.f1073$t == 1 && this.A00 == bsn2.A00 && this.A01 == bsn2.A01 && this.A02 == bsn2.A02;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA01;
        int iHashCode;
        switch (this.f1073$t) {
            case 0:
                iA01 = (C18N.A06(this.A02) + this.A00) * 31;
                iHashCode = AbstractC56782gY.A02(this.A01);
                break;
            case 1:
                iA01 = AbstractC56782gY.A01(this.A00 * 31, this.A01);
                iHashCode = this.A02.hashCode();
                break;
            default:
                return super.hashCode();
        }
        return iA01 + iHashCode;
    }

    public BSN(EnumC34131dQ enumC34131dQ, int i, boolean z) {
        this.f1073$t = 1;
        this.A00 = i;
        this.A01 = z;
        this.A02 = enumC34131dQ;
    }

    public BSN() {
        this.f1073$t = 0;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.f1073$t = 0;
        this.A02 = arrayListA0t;
        this.A00 = 0;
        this.A01 = false;
    }
}
