package p000X;

/* loaded from: classes8.dex */
public final class J9L {
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9L) {
                J9L j9l = (J9L) obj;
                if (this.A01 != j9l.A01 || this.A00 != j9l.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0g("HeaderSpacing(topSpacingPx=", ", bottomSpacingPx=", ')', this.A01, this.A00);
    }
}
