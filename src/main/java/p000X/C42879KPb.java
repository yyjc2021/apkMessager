package p000X;

/* renamed from: X.KPb */
/* loaded from: classes8.dex */
public final class C42879KPb implements InterfaceC44198Ksg {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42879KPb) {
                C42879KPb c42879KPb = (C42879KPb) obj;
                if (!C24750yX.areEqual(this.A00, c42879KPb.A00) || !C24750yX.areEqual(this.A01, c42879KPb.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A00) + C18P.A05(this.A01);
    }

    public String toString() {
        return AbstractC36439HSu.A0s("FBCommentsCreationInput(feedbackIdEncoded=", this.A00, ", promptId=", this.A01);
    }
}
