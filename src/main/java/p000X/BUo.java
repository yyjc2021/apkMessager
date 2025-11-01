package p000X;

/* loaded from: classes6.dex */
public final class BUo extends C0JW implements E66 {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BUo) {
                BUo bUo = (BUo) obj;
                if (!C24750yX.areEqual(this.A00, bUo.A00) || !C24750yX.areEqual(this.A01, bUo.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A00) + C18P.A05(this.A01);
    }
}
