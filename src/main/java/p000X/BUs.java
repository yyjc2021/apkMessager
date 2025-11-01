package p000X;

/* loaded from: classes6.dex */
public final class BUs extends C0JW implements E69 {
    public BPz A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BUs) {
                BUs bUs = (BUs) obj;
                if (!C24750yX.areEqual(this.A00, bUs.A00) || !C24750yX.areEqual(this.A01, bUs.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, C18N.A06(this.A00));
    }
}
