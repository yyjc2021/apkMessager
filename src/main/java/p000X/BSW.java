package p000X;

/* loaded from: classes6.dex */
public final class BSW extends C0JW {
    public final int A00;
    public final Integer A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    public BSW(Integer num, String str, String str2, String str3, int i, boolean z, boolean z2, boolean z3) {
        C18P.A1I(str, str2);
        this.A02 = str;
        this.A03 = str2;
        this.A00 = i;
        this.A06 = z;
        this.A07 = z2;
        this.A04 = str3;
        this.A01 = num;
        this.A05 = z3;
    }

    public static final BSW A00(Integer num, String str, String str2, String str3, int i, boolean z, boolean z2, boolean z3) {
        C24750yX.A0I(str, str2);
        AbstractC93754aD.A1M(str3, num);
        return new BSW(num, str, str2, str3, i, z, z2, z3);
    }

    public static void A01(BSW bsw, Integer num, String str, String str2, C0WC c0wc) {
        c0wc.D60(A00(num, str, str2, bsw.A04, bsw.A00, bsw.A06, bsw.A07, bsw.A05));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BSW) {
                BSW bsw = (BSW) obj;
                if (!C24750yX.areEqual(this.A02, bsw.A02) || !C24750yX.areEqual(this.A03, bsw.A03) || this.A00 != bsw.A00 || this.A06 != bsw.A06 || this.A07 != bsw.A07 || !C24750yX.areEqual(this.A04, bsw.A04) || this.A01 != bsw.A01 || this.A05 != bsw.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA04 = AnonymousClass001.A04(this.A04, AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A02)) + this.A00) * 31, this.A06), this.A07));
        int iIntValue = this.A01.intValue();
        switch (iIntValue) {
            case 1:
                str = "EDITING";
                break;
            case 2:
                str = "SYNCING";
                break;
            case 3:
                str = "ERROR_SYNCING";
                break;
            case 4:
                str = "ERROR_DELETING";
                break;
            case 5:
                str = "SYNC_COMPLETE";
                break;
            default:
                str = "INITIAL";
                break;
        }
        return AbstractC93734aB.A00(AbstractC93754aD.A05(str, iIntValue, iA04), this.A05);
    }
}
