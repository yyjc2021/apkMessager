package p000X;

/* renamed from: X.FgV, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32977FgV {
    public long A00;
    public long A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C32977FgV) {
                C32977FgV c32977FgV = (C32977FgV) obj;
                if (!C24750yX.areEqual(this.A02, c32977FgV.A02) || !C24750yX.areEqual(this.A03, c32977FgV.A03) || this.A00 != c32977FgV.A00 || this.A01 != c32977FgV.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A01(C2N6.A04(this.A03, C2N6.A03(this.A02)), this.A00), this.A01);
    }
}
