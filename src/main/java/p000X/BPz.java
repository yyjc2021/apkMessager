package p000X;

/* loaded from: classes6.dex */
public final class BPz extends C0JW {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BPz) {
                BPz bPz = (BPz) obj;
                if (!C24750yX.areEqual(this.A00, bPz.A00) || !C24750yX.areEqual(this.A01, bPz.A01) || !C24750yX.areEqual(this.A02, bPz.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00)));
    }
}
