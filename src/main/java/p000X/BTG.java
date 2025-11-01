package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class BTG extends C0JW {

    /* renamed from: $t */
    public final int f1109$t;
    public final Object A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTG(int i) {
        this(null, 31, false);
        this.f1109$t = i;
        if (i != 0) {
        } else {
            this.f1109$t = 0;
            this((List) C17700kr.A00, false, false, false, false);
        }
    }

    public static final BTG A00(InterfaceC60216UDy interfaceC60216UDy, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(interfaceC60216UDy, 2);
        return new BTG(interfaceC60216UDy, z, z2, z3, z4);
    }

    public final BTG A01(AbstractC52479Po3 abstractC52479Po3, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        AbstractC52479Po3 abstractC52479Po32 = abstractC52479Po3;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.A03;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : this.A02;
        boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : this.A01;
        if (abstractC52479Po3 == null) {
            abstractC52479Po32 = (AbstractC52479Po3) this.A00;
        }
        boolean zBooleanValue4 = bool4 != null ? bool4.booleanValue() : this.A04;
        C24750yX.A0G(abstractC52479Po32, 2);
        return new BTG(abstractC52479Po32, zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4);
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        switch (this.f1109$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BTG)) {
                    return false;
                }
                BTG btg = (BTG) obj;
                return btg.f1109$t == 0 && this.A02 == btg.A02 && this.A01 == btg.A01 && this.A03 == btg.A03 && this.A04 == btg.A04 && C24750yX.areEqual(this.A00, btg.A00);
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BTG)) {
                    return false;
                }
                BTG btg2 = (BTG) obj;
                if (btg2.f1109$t != 1 || this.A02 != btg2.A02 || this.A03 != btg2.A03 || !C24750yX.areEqual(this.A00, btg2.A00) || this.A04 != btg2.A04) {
                    return false;
                }
                z = this.A01;
                z2 = btg2.A01;
                break;
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BTG)) {
                    return false;
                }
                BTG btg3 = (BTG) obj;
                if (btg3.f1109$t != 2 || this.A03 != btg3.A03 || this.A02 != btg3.A02 || !C24750yX.areEqual(this.A00, btg3.A00) || this.A01 != btg3.A01) {
                    return false;
                }
                z = this.A04;
                z2 = btg3.A04;
                break;
            default:
                return super.equals(obj);
        }
        return z == z2;
    }

    public int hashCode() {
        int iA01;
        boolean z;
        int iA02;
        switch (this.f1109$t) {
            case 0:
                iA01 = AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A02), this.A01), this.A03), this.A04);
                iA02 = this.A00.hashCode();
                return iA01 + iA02;
            case 1:
                iA01 = AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, AbstractC56782gY.A01(AbstractC93734aB.A06(this.A02), this.A03)), this.A04);
                z = this.A01;
                iA02 = AbstractC56782gY.A02(z);
                return iA01 + iA02;
            case 2:
                iA01 = AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, AbstractC56782gY.A01(AbstractC93734aB.A06(this.A03), this.A02)), this.A01);
                z = this.A04;
                iA02 = AbstractC56782gY.A02(z);
                return iA01 + iA02;
            default:
                return super.hashCode();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTG(boolean z, boolean z2) {
        this((List) C17700kr.A00, false, false, z, z2);
        this.f1109$t = 0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BTG(AbstractC52479Po3 abstractC52479Po3, int i, boolean z) {
        boolean z2 = z;
        AbstractC52479Po3 abstractC52479Po32 = abstractC52479Po3;
        this.f1109$t = 2;
        this((i & 4) != 0 ? new P7a(100L) : abstractC52479Po32, false, false, false, (i & 16) != 0 ? false : z2);
    }

    public BTG(List list, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f1109$t = 0;
        this.A02 = z;
        this.A01 = z2;
        this.A03 = z3;
        this.A04 = z4;
        this.A00 = list;
    }

    public BTG(InterfaceC60216UDy interfaceC60216UDy, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f1109$t = 1;
        C24750yX.A0G(interfaceC60216UDy, 3);
        this.A02 = z;
        this.A03 = z2;
        this.A00 = interfaceC60216UDy;
        this.A04 = z3;
        this.A01 = z4;
    }

    public BTG(AbstractC52479Po3 abstractC52479Po3, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f1109$t = 2;
        C24750yX.A0G(abstractC52479Po3, 3);
        this.A03 = z;
        this.A02 = z2;
        this.A00 = abstractC52479Po3;
        this.A01 = z3;
        this.A04 = z4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BTG(InterfaceC60216UDy interfaceC60216UDy, int i, boolean z, boolean z2, boolean z3) {
        boolean z4 = z3;
        InterfaceC60216UDy interfaceC60216UDy2 = interfaceC60216UDy;
        boolean z5 = z2;
        this.f1109$t = 1;
        this((i & 4) != 0 ? U5H.A01 : interfaceC60216UDy2, z, (i & 2) != 0 ? true : z5, false, (i & 16) != 0 ? false : z4);
    }
}
