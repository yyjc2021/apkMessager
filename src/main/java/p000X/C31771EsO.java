package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.EsO, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31771EsO extends C0JW {

    /* renamed from: $t */
    public final int f1728$t;
    public final Object A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    /* JADX WARN: Illegal instructions before constructor call */
    public C31771EsO(int i) {
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        this.f1728$t = i;
        if (i != 0) {
            i2 = 1;
            this.f1728$t = 1;
            z = false;
            z2 = false;
            z3 = false;
        } else {
            i2 = 0;
            this.f1728$t = 0;
            z = false;
            z2 = false;
            z3 = false;
        }
        this(null, i2, z, z2, z3);
    }

    public boolean equals(Object obj) {
        C31771EsO c31771EsO;
        boolean z;
        boolean z2;
        switch (this.f1728$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C31771EsO)) {
                    return false;
                }
                c31771EsO = (C31771EsO) obj;
                if (c31771EsO.f1728$t != 0 || this.A03 != c31771EsO.A03 || this.A01 != c31771EsO.A01) {
                    return false;
                }
                z = this.A02;
                z2 = c31771EsO.A02;
                break;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C31771EsO)) {
                    return false;
                }
                C31771EsO c31771EsO2 = (C31771EsO) obj;
                return c31771EsO2.f1728$t == 1 && this.A02 == c31771EsO2.A02 && C24750yX.areEqual(this.A00, c31771EsO2.A00) && this.A01 == c31771EsO2.A01 && this.A03 == c31771EsO2.A03;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C31771EsO)) {
                    return false;
                }
                c31771EsO = (C31771EsO) obj;
                if (c31771EsO.f1728$t != 2 || this.A02 != c31771EsO.A02 || this.A03 != c31771EsO.A03) {
                    return false;
                }
                z = this.A01;
                z2 = c31771EsO.A01;
                break;
                break;
            default:
                return super.equals(obj);
        }
        return z == z2 && C24750yX.areEqual(this.A00, c31771EsO.A00);
    }

    public int hashCode() {
        int iA01;
        int iA02;
        Object obj;
        switch (this.f1728$t) {
            case 0:
                iA01 = AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A03), this.A01), this.A02);
                obj = this.A00;
                iA02 = obj == null ? 0 : obj.hashCode();
                return iA01 + iA02;
            case 1:
                iA01 = AbstractC56782gY.A01((AbstractC93734aB.A06(this.A02) + AnonymousClass001.A00(this.A00)) * 31, this.A01);
                iA02 = AbstractC56782gY.A02(this.A03);
                return iA01 + iA02;
            case 2:
                iA01 = AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A02), this.A03), this.A01);
                obj = this.A00;
                return iA01 + iA02;
            default:
                return super.hashCode();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C31771EsO(int i, boolean z) {
        boolean z2 = z;
        this.f1728$t = 1;
        this(null, 1, false, false, (i & 8) != 0 ? false : z2);
    }

    @NeverInline
    public C31771EsO(Object obj, int i, boolean z, boolean z2, boolean z3) {
        this.f1728$t = i;
        this.A02 = z;
        this.A00 = obj;
        this.A01 = z2;
        this.A03 = z3;
    }

    public C31771EsO(InterfaceC164647mX interfaceC164647mX, boolean z, boolean z2, boolean z3) {
        this.f1728$t = 2;
        this.A02 = z;
        this.A03 = z2;
        this.A01 = z3;
        this.A00 = interfaceC164647mX;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C31771EsO() {
        this(null, 0, false, false, false);
        this.f1728$t = 0;
    }
}
