package p000X;

/* loaded from: classes9.dex */
public final class LVN extends MMU {
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LVN) {
                LVN lvn = (LVN) obj;
                if (!C24750yX.areEqual(this.A00, lvn.A00) || !C24750yX.areEqual(this.A02, lvn.A02) || !C24750yX.areEqual(this.A01, lvn.A01) || this.A03 != lvn.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A00))), this.A03);
    }
}
