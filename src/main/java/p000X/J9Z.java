package p000X;

/* loaded from: classes8.dex */
public final class J9Z {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9Z) {
                J9Z j9z = (J9Z) obj;
                if (!C24750yX.areEqual(this.A00, j9z.A00) || !C24750yX.areEqual(this.A01, j9z.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C18P.A05(this.A00) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        return AbstractC36439HSu.A0s("SummarizeResponse(promptContent=", this.A00, ", responseId=", this.A01);
    }
}
