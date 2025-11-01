package p000X;

import java.util.List;

/* renamed from: X.80q */
/* loaded from: classes5.dex */
public final class C80q {
    public final AbstractC200879g0 A00;
    public final InterfaceC22083AfQ A01;
    public final List A02;

    public C80q(AbstractC200879g0 abstractC200879g0) {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 1);
        this.A02 = c17700kr;
        this.A00 = abstractC200879g0;
        this.A01 = null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C80q) {
                C80q c80q = (C80q) obj;
                if (!C24750yX.areEqual(this.A02, c80q.A02) || !C24750yX.areEqual(this.A00, c80q.A00) || !C24750yX.areEqual(this.A01, c80q.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((C18N.A06(this.A02) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RecommendationResult(notFilteredRecommendation=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC36434HSp.A00(63));
        sbA0k.append(this.A00);
        sbA0k.append(", triggerRule=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    public C80q(List list) {
        this.A02 = list;
        this.A00 = null;
        this.A01 = null;
    }

    public C80q(InterfaceC22083AfQ interfaceC22083AfQ) {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 1);
        this.A02 = c17700kr;
        this.A00 = null;
        this.A01 = interfaceC22083AfQ;
    }
}
