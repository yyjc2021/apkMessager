package p000X;

/* loaded from: classes7.dex */
public final class EGF {
    public final C30333EIp A00;
    public final Double A01;

    public EGF(C30333EIp c30333EIp, Double d) {
        this.A01 = d;
        this.A00 = c30333EIp;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EGF) {
                EGF egf = (EGF) obj;
                if (!C24750yX.areEqual(this.A01, egf.A01) || !C24750yX.areEqual(this.A00, egf.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A03(this.A01));
    }
}
