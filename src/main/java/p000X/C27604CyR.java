package p000X;

/* renamed from: X.CyR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27604CyR {
    public final int A00;
    public final long A01;
    public final UBW A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;

    public C27604CyR(UBW ubw, String str, int i, long j, boolean z) {
        C2N6.A07(ubw, "clickListener");
        this.A02 = ubw;
        this.A01 = j;
        this.A04 = true;
        this.A05 = z;
        C2N6.A07(str, "subtitle");
        this.A03 = str;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C27604CyR) {
                C27604CyR c27604CyR = (C27604CyR) obj;
                if (!C24750yX.areEqual(this.A02, c27604CyR.A02) || this.A01 != c27604CyR.A01 || this.A05 != c27604CyR.A05 || !C24750yX.areEqual(this.A03, c27604CyR.A03) || this.A00 != c27604CyR.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A03, C2N6.A02((C2N6.A01(C2N6.A03(this.A02), this.A01) * 31) + 1231, this.A05)) * 31) + this.A00;
    }
}
