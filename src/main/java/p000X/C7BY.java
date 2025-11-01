package p000X;

/* renamed from: X.7BY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7BY {
    public final LBI A00;
    public final LBJ A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public C7BY(LBI lbi, LBJ lbj, String str, String str2, String str3) {
        this.A02 = str;
        this.A00 = lbi;
        this.A01 = lbj;
        this.A03 = str2;
        this.A04 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7BY) {
                C7BY c7by = (C7BY) obj;
                if (!C24750yX.areEqual(this.A02, c7by.A02) || this.A00 != c7by.A00 || this.A01 != c7by.A01 || !C24750yX.areEqual(this.A03, c7by.A03) || !C24750yX.areEqual(this.A04, c7by.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, (((C2N6.A03(this.A02) * 31) + this.A00.ordinal()) * 31) + this.A01.ordinal()));
    }
}
