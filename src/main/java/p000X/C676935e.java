package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.35e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C676935e extends C3B9 {
    public final C4GS A00 = new C4GS() { // from class: X.3Pl
        @Override // p000X.C4GS
        public final void CEv(String str) {
            C676935e c676935e = this.A00;
            if (((C3B9) c676935e).A01) {
                C0CT.A00(OdexSchemeArtXdex.STATE_PGO_NEEDED, -266781061);
            }
            boolean zA0W = C24750yX.A0W(">>>>> Dispatching to ", 1, str);
            if (zA0W) {
                String strSubstring = str.substring(21);
                C24750yX.A0C(strSubstring);
                C0CT.A01(OdexSchemeArtXdex.STATE_PGO_NEEDED, strSubstring, 764232983);
            }
            ((C3B9) c676935e).A01 = zA0W;
        }
    };
    public final C80313o6 A01 = (C80313o6) C272118f.A01(98549);

    @NeverInline
    public C676935e() {
    }
}
