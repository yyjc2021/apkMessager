package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.5Qz */
/* loaded from: classes4.dex */
public final class C112895Qz {
    public final C5R0 A00 = (C5R0) C272118f.A01(49656);

    public static void A00(C2d6 c2d6, C48c c48c, int i) {
        c48c.Ck8(GPS.A01(c2d6.persistentIndex), i);
        c48c.Ck8(GPS.A00(c2d6.persistentIndex), i);
    }

    public C2L6 A01() {
        FbUserSession fbUserSessionA01 = C1BN.A01();
        C5R0 c5r0 = this.A00;
        C5R1 c5r1 = c5r0.A02;
        C24750yX.A0G(fbUserSessionA01, 0);
        int iA00 = C5R1.A00(c5r1);
        int iA002 = C5R1.A00(c5r1);
        int iA03 = c5r1.A03();
        int iA05 = c5r1.A05();
        int iA06 = c5r1.A06();
        int iA052 = c5r1.A05();
        C48c c48cA0V = C18P.A0V(c5r0.A00);
        C2d6 c2d6 = C2d6.A02;
        c48cA0V.Ck8(GPS.A01(c2d6.persistentIndex), iA00);
        c48cA0V.Ck8(GPS.A00(c2d6.persistentIndex), iA002);
        C2d6 c2d62 = C2d6.A03;
        A00(c2d62, c48cA0V, iA03);
        A00(C2d6.A01, c48cA0V, iA05);
        A00(C2d6.A04, c48cA0V, iA06);
        C2d6 c2d63 = C2d6.A05;
        A00(c2d63, c48cA0V, iA052);
        c48cA0V.commit();
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w.A0i(c5r0.A03(), "image_sizes");
        c2l6A0w.A0r("animated_image_format", "WEBP,GIF");
        c2l6A0w.A0i(c5r0.A03(), "animated_image_sizes");
        C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
        String string = c2d6.persistentIndex.toString();
        C0M4 c0m4 = c5r0.A01;
        Integer numValueOf = Integer.valueOf(((G7l) c0m4.get()).A00());
        c2l6A0w2.A0r(string, StringFormatUtil.formatStrLocaleSafe("%dx%d", numValueOf, numValueOf));
        c2l6A0w.A0i(c2l6A0w2, "thread_theme_background_sizes");
        C2L6 c2l6A0w3 = AbstractC93734aB.A0w(c38941mF);
        String string2 = c2d62.persistentIndex.toString();
        Integer numValueOf2 = Integer.valueOf(C0CS.A00(((G7l) c0m4.get()).A00, 50.0f));
        c2l6A0w3.A0r(string2, StringFormatUtil.formatStrLocaleSafe("%dx%d", numValueOf2, numValueOf2));
        String string3 = c2d63.persistentIndex.toString();
        Integer numValueOf3 = Integer.valueOf(C0CS.A00(((G7l) c0m4.get()).A00, 24.0f));
        c2l6A0w3.A0r(string3, StringFormatUtil.formatStrLocaleSafe("%dx%d", numValueOf3, numValueOf3));
        c2l6A0w.A0i(c2l6A0w3, "thread_theme_icon_sizes");
        C2L6 c2l6A0w4 = AbstractC93734aB.A0w(c38941mF);
        String string4 = c2d62.persistentIndex.toString();
        Integer numValueOf4 = Integer.valueOf(((G7l) c0m4.get()).A00.getResources().getDimensionPixelSize(2132344901));
        c2l6A0w4.A0r(string4, StringFormatUtil.formatStrLocaleSafe("%dx%d", numValueOf4, numValueOf4));
        String string5 = c2d63.persistentIndex.toString();
        Integer numValueOf5 = Integer.valueOf(((G7l) c0m4.get()).A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002c));
        c2l6A0w4.A0r(string5, StringFormatUtil.formatStrLocaleSafe("%dx%d", numValueOf5, numValueOf5));
        c2l6A0w.A0i(c2l6A0w4, "thread_theme_reaction_sizes");
        return c2l6A0w;
    }
}
