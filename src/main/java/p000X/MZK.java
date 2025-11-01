package p000X;

/* loaded from: classes9.dex */
public final class MZK {
    public int A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MZK) {
                MZK mzk = (MZK) obj;
                if (!C24750yX.areEqual(this.A01, mzk.A01) || this.A00 != mzk.A00) {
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
        return AbstractC10760Rg.A0p("AuthTicketCapabilities(name=", this.A01, ", ttl=", ')', this.A00);
    }
}
