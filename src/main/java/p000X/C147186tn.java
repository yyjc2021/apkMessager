package p000X;

/* renamed from: X.6tn */
/* loaded from: classes4.dex */
public final class C147186tn implements InterfaceC21900AcK {
    public final int A00;
    public final int A01;
    public final int A02;
    public final InterfaceC22548AnS A03;
    public final Integer A04;

    public C147186tn(InterfaceC22548AnS interfaceC22548AnS, Integer num, int i, int i2, int i3) {
        this.A00 = i;
        this.A03 = interfaceC22548AnS;
        this.A04 = num;
        this.A01 = i2;
        this.A02 = i3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C147186tn) {
                C147186tn c147186tn = (C147186tn) obj;
                if (this.A00 != c147186tn.A00 || !C24750yX.areEqual(this.A03, c147186tn.A03) || !C24750yX.areEqual(this.A04, c147186tn.A04) || this.A01 != c147186tn.A01 || this.A02 != c147186tn.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C2N6.A04(this.A04, C2N6.A04(this.A03, this.A00 + 31)) * 31) + this.A01) * 31) + this.A02;
    }
}
