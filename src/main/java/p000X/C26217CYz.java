package p000X;

/* renamed from: X.CYz */
/* loaded from: classes6.dex */
public final class C26217CYz {
    public String A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C26217CYz) {
                C26217CYz c26217CYz = (C26217CYz) obj;
                if (this.A01 != c26217CYz.A01 || !C24750yX.areEqual(this.A00, c26217CYz.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A06(this.A01) + C18P.A05(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIMemoryUIState(isMemoryUpdated=");
        sbA0k.append(this.A01);
        sbA0k.append(", memoryDisclosureText=");
        return AbstractC22360AkL.A0t(this.A00, sbA0k);
    }
}
