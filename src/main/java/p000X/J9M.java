package p000X;

/* loaded from: classes8.dex */
public final class J9M {
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9M) {
                J9M j9m = (J9M) obj;
                if (this.A01 != j9m.A01 || this.A00 != j9m.A00) {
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
        return AbstractC10760Rg.A0g("LineBreakSpacingConfig(spacingPx=", ", listSpacingPx=", ')', this.A01, this.A00);
    }
}
