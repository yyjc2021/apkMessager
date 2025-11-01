package p000X;

/* renamed from: X.1zz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C45911zz {
    public final C1GB A00;
    public final C57162hE A01;
    public final C45901zy A02;
    public final U9Q A03;
    public final C4C0 A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public C45911zz(C1GB c1gb, C57162hE c57162hE, C45901zy c45901zy, U9Q u9q, C4C0 c4c0, String str, String str2, String str3) {
        this.A04 = c4c0;
        this.A05 = str;
        this.A03 = u9q;
        this.A00 = c1gb;
        this.A06 = str2;
        this.A01 = c57162hE;
        this.A02 = c45901zy;
        this.A07 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C45911zz) {
                C45911zz c45911zz = (C45911zz) obj;
                if (!C24750yX.areEqual(this.A04, c45911zz.A04) || !C24750yX.areEqual(this.A05, c45911zz.A05) || !C24750yX.areEqual(this.A03, c45911zz.A03) || !C24750yX.areEqual(this.A00, c45911zz.A00) || !C24750yX.areEqual(this.A06, c45911zz.A06) || !C24750yX.areEqual(this.A01, c45911zz.A01) || !C24750yX.areEqual(this.A02, c45911zz.A02) || !C24750yX.areEqual(this.A07, c45911zz.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A02, C2N6.A04(this.A01, (C2N6.A04(this.A06, C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A04(this.A05, C2N6.A03(this.A04))))) * 31) + 1237)));
    }
}
