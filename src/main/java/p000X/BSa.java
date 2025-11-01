package p000X;

/* loaded from: classes6.dex */
public final class BSa extends C0JW {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final boolean A09;

    public BSa(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z) {
        this.A01 = str;
        this.A05 = str2;
        this.A07 = str3;
        this.A00 = str4;
        this.A03 = str5;
        this.A06 = str6;
        this.A04 = str7;
        this.A08 = str8;
        this.A09 = z;
        this.A02 = str9;
    }

    public static boolean A00(BSa bSa, Object obj, C0WC c0wc) {
        return c0wc.AH4(obj, new BSa(bSa.A01, bSa.A05, bSa.A07, bSa.A00, bSa.A03, bSa.A06, bSa.A04, bSa.A08, bSa.A02, true));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BSa) {
                BSa bSa = (BSa) obj;
                if (!C24750yX.areEqual(this.A01, bSa.A01) || !C24750yX.areEqual(this.A05, bSa.A05) || !C24750yX.areEqual(this.A07, bSa.A07) || !C24750yX.areEqual(this.A00, bSa.A00) || !C24750yX.areEqual(this.A03, bSa.A03) || !C24750yX.areEqual(this.A06, bSa.A06) || !C24750yX.areEqual(this.A04, bSa.A04) || !C24750yX.areEqual(this.A08, bSa.A08) || this.A09 != bSa.A09 || !C24750yX.areEqual(this.A02, bSa.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(((((((((((((((C18P.A05(this.A01) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A00)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A08)) * 31, this.A09) + AbstractC93734aB.A04(this.A02);
    }

    public BSa() {
        this(null, null, null, null, null, null, null, null, null, false);
    }
}
