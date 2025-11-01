package p000X;

/* renamed from: X.9HS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9HS extends C0JW {
    public final String A00;
    public final String A01;
    public final C0K4 A02 = C187098rB.A00(C0RG.A0C, this, 27);
    public final boolean A03;
    public final boolean A04;

    public C9HS(String str, String str2, boolean z, boolean z2) {
        this.A00 = str;
        this.A01 = str2;
        this.A04 = z;
        this.A03 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HS) {
                C9HS c9hs = (C9HS) obj;
                if (!C24750yX.areEqual(this.A00, c9hs.A00) || !C24750yX.areEqual(this.A01, c9hs.A01) || this.A04 != c9hs.A04 || this.A03 != c9hs.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00)), this.A04), this.A03);
    }
}
