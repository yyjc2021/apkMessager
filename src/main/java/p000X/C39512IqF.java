package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.IqF */
/* loaded from: classes8.dex */
public final class C39512IqF extends AbstractC40253J6q {
    public InterfaceC44171KsF A00;
    public String A01;

    @NeverInline
    public C39512IqF(InterfaceC44171KsF interfaceC44171KsF, String str) {
        this.A00 = interfaceC44171KsF;
        this.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39512IqF) {
                C39512IqF c39512IqF = (C39512IqF) obj;
                if (!C24750yX.areEqual(this.A00, c39512IqF.A00) || !C24750yX.areEqual(this.A01, c39512IqF.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C18N.A06(this.A00) + C18P.A05(this.A01)) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SuggestionsSearchScreen(typeaheadContent=");
        sbA0k.append(this.A00);
        sbA0k.append(", eyebrowText=");
        sbA0k.append(this.A01);
        sbA0k.append(", emphasizedText=");
        return AbstractC22360AkL.A0t(null, sbA0k);
    }

    public C39512IqF() {
        this.A00 = C42812KMj.A00;
        this.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
