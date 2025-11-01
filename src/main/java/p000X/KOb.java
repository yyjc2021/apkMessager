package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class KOb implements InterfaceC44494Kxb {
    public String A00;
    public String A01;
    public List A02;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "p13n_transparency";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KOb) {
                KOb kOb = (KOb) obj;
                if (!C24750yX.areEqual(this.A00, kOb.A00) || !C24750yX.areEqual(this.A02, kOb.A02) || !C24750yX.areEqual(this.A01, kOb.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AnonymousClass002.A03(this.A02, AbstractC93734aB.A03(this.A00)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GenAIP13NTransparencySectionContent(annotation=");
        sbA0k.append(this.A00);
        sbA0k.append(", signals=");
        sbA0k.append(this.A02);
        sbA0k.append(", responseId=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
