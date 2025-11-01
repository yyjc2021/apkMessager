package p000X;

/* loaded from: classes10.dex */
public final class P16 extends C0JW {
    public final long A00;
    public final long A01;
    public final long A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;

    public P16(String str, long j, long j2, long j3, boolean z, boolean z2) {
        this.A05 = z;
        this.A04 = z2;
        this.A02 = j;
        this.A00 = j2;
        this.A01 = j3;
        this.A03 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P16) {
                P16 p16 = (P16) obj;
                if (this.A05 != p16.A05 || this.A04 != p16.A04 || this.A02 != p16.A02 || this.A00 != p16.A00 || this.A01 != p16.A01 || !C24750yX.areEqual(this.A03, p16.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A03, AnonymousClass002.A01(this.A01, AnonymousClass002.A01(this.A00, AnonymousClass002.A01(this.A02, AbstractC56782gY.A01(AbstractC56782gY.A02(this.A05) * 31, this.A04)))));
    }
}
