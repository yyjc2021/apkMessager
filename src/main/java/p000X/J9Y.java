package p000X;

/* loaded from: classes8.dex */
public final class J9Y {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9Y) {
                J9Y j9y = (J9Y) obj;
                if (!C24750yX.areEqual(this.A01, j9y.A01) || !C24750yX.areEqual(this.A00, j9y.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A01) + C18P.A05(this.A00);
    }

    public String toString() {
        return AbstractC36439HSu.A0s("GenAIP13NUISignalValue(value=", this.A01, ", id=", this.A00);
    }
}
