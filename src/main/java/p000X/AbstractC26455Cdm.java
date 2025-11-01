package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.Cdm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26455Cdm {
    public static final C26u A00(C41681s6 c41681s6, MigColorScheme migColorScheme, MigColorScheme migColorScheme2, String str, String str2, String str3, int i, boolean z) {
        MigColorScheme migColorScheme3 = migColorScheme;
        C2H9 c2h9A05 = C25463Bx1.A05(c41681s6, z ? C29V.A0A : C29V.A06, C29T.A02, migColorScheme3, str, 1, false);
        C29T c29t = C29T.A09;
        MigColorScheme migColorScheme4 = migColorScheme3;
        if (z) {
            migColorScheme4 = migColorScheme2;
        }
        C29V c29v = C29V.A09;
        C2H9 c2h9A052 = C25463Bx1.A05(c41681s6, c29v, c29t, migColorScheme4, str2, 2, false);
        if (z) {
            migColorScheme3 = migColorScheme2;
        }
        C2H9 c2h9A053 = C25463Bx1.A05(c41681s6, c29v, c29t, migColorScheme3, str3, 1, true);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1J(i);
        c26uA01.A0z(12.0f);
        c26uA01.A2R(C28u.FLEX_START);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A0p(28.0f);
        c2ggA05.A0a(28.0f);
        c2ggA05.A0r(15.0f);
        c2ggA05.A2S(C01892.camera_programmatic_sticker_glyphs_stickerglyph_event);
        c2ggA05.A2P(-1);
        c26uA01.A2O(c2ggA05);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0K();
        c26uA01.A2O(anonymousClass273A01);
        c26uA01.A2P(c2h9A05);
        c26uA01.A2P(c2h9A052);
        c26uA01.A2P(c2h9A053);
        return c26uA01;
    }
}
