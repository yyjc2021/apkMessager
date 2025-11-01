package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class KOa implements InterfaceC44494Kxb {
    public String A00;
    public List A01;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "code";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KOa) {
                KOa kOa = (KOa) obj;
                if (!C24750yX.areEqual(this.A00, kOa.A00) || !C24750yX.areEqual(this.A01, kOa.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AbstractC93734aB.A03(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CodeSectionContent(language=");
        sbA0k.append(this.A00);
        sbA0k.append(", codeBlocks=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
