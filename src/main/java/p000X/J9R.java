package p000X;

/* loaded from: classes8.dex */
public final class J9R {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9R) {
                J9R j9r = (J9R) obj;
                if (!C24750yX.areEqual(this.A00, j9r.A00) || !C24750yX.areEqual(this.A01, j9r.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC93734aB.A03(this.A00));
    }

    public String toString() {
        return AbstractC36439HSu.A0s("MEmuExtendedCaptureImage(id=", this.A00, ", uri=", this.A01);
    }
}
