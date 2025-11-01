package p000X;

/* loaded from: classes8.dex */
public final class J9O {
    public int A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9O) {
                J9O j9o = (J9O) obj;
                if (!C24750yX.areEqual(this.A01, j9o.A01) || this.A00 != j9o.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A01) + this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0p("ImagineCanvasGenerateRequest(prompt=", this.A01, ", requestIndex=", ')', this.A00);
    }
}
