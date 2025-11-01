package p000X;

/* renamed from: X.5as, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C114925as extends C0JW {
    public final long A00;
    public final C28051Cd A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;

    public C114925as(C28051Cd c28051Cd, String str, String str2, String str3, long j, boolean z, boolean z2) {
        C24750yX.A0G(c28051Cd, 5);
        this.A04 = str;
        this.A00 = j;
        this.A05 = z;
        this.A02 = str2;
        this.A01 = c28051Cd;
        this.A06 = z2;
        this.A03 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C114925as) {
                C114925as c114925as = (C114925as) obj;
                if (!C24750yX.areEqual(this.A04, c114925as.A04) || this.A00 != c114925as.A00 || this.A05 != c114925as.A05 || !C24750yX.areEqual(this.A02, c114925as.A02) || !C24750yX.areEqual(this.A01, c114925as.A01) || this.A06 != c114925as.A06 || !C24750yX.areEqual(this.A03, c114925as.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A02, AbstractC56782gY.A01(AnonymousClass002.A01(this.A00, AbstractC93734aB.A03(this.A04)), this.A05))), this.A06) + C18P.A05(this.A03);
    }
}
