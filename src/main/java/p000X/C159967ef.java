package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.List;

/* renamed from: X.7ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159967ef implements InterfaceC44494Kxb {
    public Integer A00;
    public String A01;
    public List A02;
    public boolean A03;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "footer_action";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return this.A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C159967ef) {
                C159967ef c159967ef = (C159967ef) obj;
                if (!C24750yX.areEqual(this.A01, c159967ef.A01) || this.A00 != c159967ef.A00 || !C24750yX.areEqual(this.A02, c159967ef.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AbstractC93734aB.A03(this.A01);
        Integer num = this.A00;
        return ((iA03 + (num == null ? 0 : (-1743038816) + num.intValue())) * 31) + AbstractC93734aB.A02(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FooterActionSectionContent(ctaText=");
        sbA0k.append(this.A01);
        sbA0k.append(", ctaType=");
        sbA0k.append(this.A00 != null ? "OPEN_FULL_VIEW" : StrictModeDI.empty);
        sbA0k.append(", additionalContent=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
