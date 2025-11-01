package p000X;

/* renamed from: X.6Si, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134346Si {
    public static C134346Si A04;
    public final Integer A00;
    public final Integer A01;
    public final Integer A02;
    public final boolean A03;

    static {
        Integer num = C0RG.A0Y;
        Integer num2 = C0RG.A00;
        A04 = new C134346Si(num, num2, num2, true);
    }

    public C134346Si(Integer num, Integer num2, Integer num3, boolean z) {
        C24750yX.A0G(num, 1);
        C24750yX.A0G(num2, 2);
        C24750yX.A0G(num3, 3);
        this.A01 = num;
        this.A02 = num2;
        this.A00 = num3;
        this.A03 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C134346Si c134346Si = (C134346Si) obj;
                if (this.A01 != c134346Si.A01 || this.A02 != c134346Si.A02 || this.A00 != c134346Si.A00 || this.A03 != c134346Si.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iIntValue = this.A01.intValue();
        int iHashCode = ((2 != iIntValue ? "NONE" : "LANDING_PAGE").hashCode() + iIntValue) * 31;
        int iIntValue2 = this.A02.intValue();
        int iA05 = AbstractC93754aD.A05(iIntValue2 != 0 ? "GONE" : "VISIBLE", iIntValue2, iHashCode);
        int iIntValue3 = this.A00.intValue();
        return C18N.A07(Boolean.valueOf(this.A03), AbstractC93754aD.A05(iIntValue3 != 0 ? "GONE" : "VISIBLE", iIntValue3, iA05));
    }
}
