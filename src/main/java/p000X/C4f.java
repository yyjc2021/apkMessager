package p000X;

/* loaded from: classes6.dex */
public final class C4f extends CRN {
    public String A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4f) {
                C4f c4f = (C4f) obj;
                if (!C24750yX.areEqual(this.A00, c4f.A00) || this.A01 != c4f.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC93734aB.A03(this.A00), this.A01);
    }
}
