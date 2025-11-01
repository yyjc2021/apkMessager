package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.IqB */
/* loaded from: classes8.dex */
public final class C39508IqB extends AbstractC40253J6q {
    public final InterfaceC44182KsQ A00;

    @NeverInline
    public C39508IqB(InterfaceC44182KsQ interfaceC44182KsQ) {
        C24750yX.A0G(interfaceC44182KsQ, 1);
        this.A00 = interfaceC44182KsQ;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39508IqB) && C24750yX.areEqual(this.A00, ((C39508IqB) obj).A00));
    }

    public int hashCode() {
        return C18N.A06(this.A00) + AbstractC56782gY.A00();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SuggestionScreen(imagineSuggestionResponse=");
        sbA0k.append(this.A00);
        sbA0k.append(", isUpsellBannerVisible=");
        return AbstractC36440HSv.A0i(sbA0k, false);
    }
}
