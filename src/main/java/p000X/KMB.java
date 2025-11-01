package p000X;

/* loaded from: classes8.dex */
public final class KMB implements InterfaceC44170KsE {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KMB) {
                KMB kmb = (KMB) obj;
                if (!C24750yX.areEqual(this.A00, kmb.A00) || !C24750yX.areEqual(this.A01, kmb.A01)) {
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
        return AbstractC36439HSu.A0s("SubmitPositiveFeedback(requestId=", this.A00, ", responseId=", this.A01);
    }
}
