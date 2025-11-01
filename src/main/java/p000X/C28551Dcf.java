package p000X;

import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dcf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28551Dcf implements E70 {
    public String A00 = null;
    public boolean A04 = false;
    public Function2 A03 = null;
    public List A01 = null;
    public List A02 = null;

    public C28551Dcf() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C28551Dcf) {
                C28551Dcf c28551Dcf = (C28551Dcf) obj;
                if (!C24750yX.areEqual(this.A00, c28551Dcf.A00) || this.A04 != c28551Dcf.A04 || !C24750yX.areEqual(this.A03, c28551Dcf.A03) || !C24750yX.areEqual(this.A01, c28551Dcf.A01) || !C24750yX.areEqual(this.A02, c28551Dcf.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC56782gY.A01(C18P.A05(this.A00) * 31, this.A04) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAISearchLinkUIState(sourcesUrl=");
        sbA0k.append(this.A00);
        sbA0k.append(", isSourceVisible=");
        sbA0k.append(this.A04);
        sbA0k.append(", onSourcesFooterTextClicked=");
        sbA0k.append(this.A03);
        sbA0k.append(", sourceIconUrls=");
        sbA0k.append(this.A01);
        sbA0k.append(", sources=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
