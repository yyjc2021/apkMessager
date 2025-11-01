package p000X;

/* loaded from: classes11.dex */
public final class SkO {
    public SkO A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SkO) {
                SkO skO = (SkO) obj;
                if (!C24750yX.areEqual(this.A01, skO.A01) || !C24750yX.areEqual(this.A00, skO.A00)) {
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
