package p000X;

/* loaded from: classes8.dex */
public final class J9E {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9E) {
                J9E j9e = (J9E) obj;
                if (!C24750yX.areEqual(this.A00, j9e.A00) || !C24750yX.areEqual(this.A01, j9e.A01)) {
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
        return AbstractC36439HSu.A0s("Credentials(credentialType=", this.A00, ", token=", this.A01);
    }
}
