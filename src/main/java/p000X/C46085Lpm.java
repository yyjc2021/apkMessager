package p000X;

/* renamed from: X.Lpm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46085Lpm extends C0JW {
    public double A00;
    public int A01;
    public int A02;
    public int A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46085Lpm) {
                C46085Lpm c46085Lpm = (C46085Lpm) obj;
                if (!C24750yX.areEqual(this.A04, c46085Lpm.A04) || this.A02 != c46085Lpm.A02 || Double.compare(this.A00, c46085Lpm.A00) != 0 || this.A03 != c46085Lpm.A03 || this.A01 != c46085Lpm.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AbstractC93734aB.A03(this.A04) + this.A02) * 31) + AbstractC123145qx.A00(this.A00)) * 31) + this.A03) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OdinTokenPredictionResult(token=");
        sbA0k.append(this.A04);
        sbA0k.append(", label=");
        sbA0k.append(this.A02);
        sbA0k.append(", confidence=");
        sbA0k.append(this.A00);
        sbA0k.append(", startIndex=");
        sbA0k.append(this.A03);
        sbA0k.append(", endIndex=");
        return AbstractC36440HSv.A0h(sbA0k, this.A01);
    }
}
