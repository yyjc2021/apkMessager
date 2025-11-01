package p000X;

/* loaded from: classes6.dex */
public final class BRX extends C0JW {
    public final String A00;
    public final boolean A01;

    public BRX(String str, boolean z) {
        this.A00 = str;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRX) {
                BRX brx = (BRX) obj;
                if (!C24750yX.areEqual(this.A00, brx.A00) || this.A01 != brx.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC93734aB.A03(this.A00), this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MigTextInputError(errorMessage=");
        sbA0k.append(this.A00);
        sbA0k.append(", showErrorIcon=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
