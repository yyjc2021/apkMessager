package p000X;

/* loaded from: classes9.dex */
public final class LVL extends MMU {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LVL) {
                LVL lvl = (LVL) obj;
                if (!C24750yX.areEqual(this.A01, lvl.A01) || !C24750yX.areEqual(this.A02, lvl.A02) || !C24750yX.areEqual(this.A00, lvl.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A00, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A01)));
    }
}
