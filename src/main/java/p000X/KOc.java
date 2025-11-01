package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class KOc implements InterfaceC44494Kxb {
    public C40958JZn A00;
    public List A01;
    public boolean A02;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "multiple_response";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return this.A02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KOc) {
                KOc kOc = (KOc) obj;
                if (!C24750yX.areEqual(this.A01, kOc.A01) || !C24750yX.areEqual(this.A00, kOc.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass001.A00(this.A01) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MultipleResponseSectionContent(responses=");
        sbA0k.append(this.A01);
        sbA0k.append(", surveyMetadata=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
