package p000X;

/* renamed from: X.6jS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141366jS extends C0JW {
    public final int A00;
    public final long A01;
    public final long A02;
    public final Integer A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    public C141366jS(Integer num, String str, int i, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(num, 8);
        this.A01 = j;
        this.A04 = str;
        this.A02 = j2;
        this.A06 = z;
        this.A05 = z2;
        this.A08 = z3;
        this.A00 = i;
        this.A03 = num;
        this.A07 = z4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C141366jS) {
                C141366jS c141366jS = (C141366jS) obj;
                if (this.A01 != c141366jS.A01 || !C24750yX.areEqual(this.A04, c141366jS.A04) || this.A02 != c141366jS.A02 || this.A06 != c141366jS.A06 || this.A05 != c141366jS.A05 || this.A08 != c141366jS.A08 || this.A00 != c141366jS.A00 || this.A03 != c141366jS.A03 || this.A07 != c141366jS.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = (AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A01(this.A02, AnonymousClass001.A04(this.A04, AnonymousClass002.A00(this.A01))), this.A06), this.A05), this.A08) + this.A00) * 31;
        int iIntValue = this.A03.intValue();
        return AbstractC93734aB.A00(AbstractC93754aD.A05(1 != iIntValue ? "STYLE_1" : "STYLE_2", iIntValue, iA01), this.A07);
    }
}
