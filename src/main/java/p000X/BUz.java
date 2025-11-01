package p000X;

/* loaded from: classes6.dex */
public final class BUz extends C0JW implements E6G {
    public CL4 A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BUz) {
                BUz bUz = (BUz) obj;
                if (this.A01 != bUz.A01 || this.A00 != bUz.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A06(this.A01));
    }
}
