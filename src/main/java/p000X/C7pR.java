package p000X;

/* renamed from: X.7pR */
/* loaded from: classes5.dex */
public final class C7pR extends C0JW implements InterfaceC21909AcT {
    public final long A00;
    public final C186418px A01;
    public final boolean A02;
    public final String A03;
    public final String A04;
    public final String A05;

    public C7pR(C186418px c186418px, String str, String str2, String str3, long j, boolean z) {
        this.A00 = j;
        this.A05 = str;
        this.A04 = str2;
        this.A03 = str3;
        this.A01 = c186418px;
        this.A02 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7pR) {
                C7pR c7pR = (C7pR) obj;
                if (this.A00 != c7pR.A00 || !C24750yX.areEqual(this.A05, c7pR.A05) || !C24750yX.areEqual(this.A04, c7pR.A04) || !C24750yX.areEqual(this.A03, c7pR.A03) || !C24750yX.areEqual(this.A01, c7pR.A01) || this.A02 != c7pR.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A01, (((AnonymousClass001.A04(this.A05, C18O.A00(this.A00) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A03)) * 31), this.A02);
    }
}
