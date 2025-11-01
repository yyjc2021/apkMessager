package p000X;

/* loaded from: classes8.dex */
public final class KOH implements InterfaceC44186KsU {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KOH) {
                KOH koh = (KOH) obj;
                if (!C24750yX.areEqual(this.A00, koh.A00) || !C24750yX.areEqual(this.A01, koh.A01) || !C24750yX.areEqual(this.A02, koh.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00)));
    }

    public String toString() {
        return AbstractC10760Rg.A14("Finished(content=", this.A00, ", requestId=", this.A01, ", responseId=", this.A02, ')');
    }
}
