package p000X;

/* renamed from: X.GpD */
/* loaded from: classes7.dex */
public final class C35270GpD implements InterfaceC21876Abv {
    public final int A00;
    public final int A01;
    public final int A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    public C35270GpD(int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A00 = i;
        this.A03 = z;
        this.A04 = z2;
        this.A05 = z3;
        this.A06 = z4;
        this.A07 = z5;
        this.A01 = i2;
        this.A02 = i3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C35270GpD) {
                C35270GpD c35270GpD = (C35270GpD) obj;
                if (this.A00 != c35270GpD.A00 || this.A03 != c35270GpD.A03 || this.A04 != c35270GpD.A04 || this.A05 != c35270GpD.A05 || this.A06 != c35270GpD.A06 || this.A07 != c35270GpD.A07 || this.A01 != c35270GpD.A01 || this.A02 != c35270GpD.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A02(this.A00 + 31, this.A03) * 31) + 1237, this.A04), this.A05), this.A06), this.A07) * 31) + this.A01) * 31) + this.A02;
    }
}
