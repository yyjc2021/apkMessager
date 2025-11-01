package p000X;

/* renamed from: X.ErZ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31734ErZ extends C0JW {
    public long A00;
    public long A01;
    public long A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31734ErZ) {
                C31734ErZ c31734ErZ = (C31734ErZ) obj;
                if (!C24750yX.areEqual(this.A03, c31734ErZ.A03) || this.A00 != c31734ErZ.A00 || this.A02 != c31734ErZ.A02 || !C24750yX.areEqual(this.A04, c31734ErZ.A04) || this.A01 != c31734ErZ.A01 || !C24750yX.areEqual(this.A05, c31734ErZ.A05) || this.A06 != c31734ErZ.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A05, AnonymousClass002.A01(this.A01, AnonymousClass001.A04(this.A04, AnonymousClass002.A01(this.A02, AnonymousClass002.A01(this.A00, AbstractC93734aB.A03(this.A03)))))) + AbstractC56782gY.A02(this.A06);
    }
}
