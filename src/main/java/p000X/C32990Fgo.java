package p000X;

/* renamed from: X.Fgo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32990Fgo {
    public FNT A00;
    public FON A01;
    public Boolean A02;
    public Boolean A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C32990Fgo) {
                C32990Fgo c32990Fgo = (C32990Fgo) obj;
                if (C24750yX.areEqual(this.A04, c32990Fgo.A04) && this.A01 == c32990Fgo.A01) {
                    "".equals("");
                    if (!C24750yX.areEqual(this.A02, c32990Fgo.A02) || !C24750yX.areEqual(this.A03, c32990Fgo.A03) || !C24750yX.areEqual(this.A05, c32990Fgo.A05) || !C24750yX.areEqual(this.A06, c32990Fgo.A06) || this.A00 != c32990Fgo.A00 || !C24750yX.areEqual(this.A07, c32990Fgo.A07)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A04, 28629151);
        int iA042 = C2N6.A04(this.A06, (C2N6.A04(this.A05, (((((((((((C2N6.A04(this.A03, ((C2N6.A04(this.A02, AnonymousClass002.A03("", (((((iA04 * 31) + AbstractC165647oU.A08(this.A01)) * 31) - 1) * 31) * 31)) * 31) * 31) * 31) * 31) * 31) * 31) * 31) * 31) - 1) * 31) * 31) * 31) - 1) * 31) * 31) * 31) - 1) * 31;
        return C2N6.A04(this.A07, ((((((((iA042 * 31) + AbstractC165647oU.A08(this.A00)) * 31) - 1) * 31) - 1) * 31) - 1) * 31) * 31 * 31;
    }
}
