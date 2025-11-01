package p000X;

/* renamed from: X.Dch, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28553Dch implements InterfaceC44173KsH {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C28553Dch) {
                C28553Dch c28553Dch = (C28553Dch) obj;
                if (!C24750yX.areEqual(this.A00, c28553Dch.A00) || !C24750yX.areEqual(this.A02, c28553Dch.A02) || !C24750yX.areEqual(this.A01, c28553Dch.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A00)));
    }

    public String toString() {
        return AbstractC10760Rg.A14("LogSuggestionPillImpression(id=", this.A00, ", title=", this.A02, ", pillIndex=", this.A01, ')');
    }
}
