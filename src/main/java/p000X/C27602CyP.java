package p000X;

/* renamed from: X.CyP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27602CyP {
    public final SkO A00;
    public final CY7 A01;
    public final UBW A02;
    public final CharSequence A03;
    public final CharSequence A04;
    public final String A05;

    public C27602CyP(SkO skO, CY7 cy7, UBW ubw, CharSequence charSequence, CharSequence charSequence2, String str) {
        this.A02 = ubw;
        this.A05 = str;
        this.A00 = skO;
        this.A01 = cy7;
        this.A03 = charSequence;
        C2N6.A07(charSequence2, "title");
        this.A04 = charSequence2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C27602CyP) {
                C27602CyP c27602CyP = (C27602CyP) obj;
                if (!C24750yX.areEqual(this.A02, c27602CyP.A02) || !C24750yX.areEqual(this.A05, c27602CyP.A05) || !C24750yX.areEqual(this.A00, c27602CyP.A00) || !C24750yX.areEqual(this.A01, c27602CyP.A01) || !C24750yX.areEqual(this.A03, c27602CyP.A03) || !C24750yX.areEqual(this.A04, c27602CyP.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A04(this.A05, C2N6.A03(this.A02)))))) * 31;
    }
}
