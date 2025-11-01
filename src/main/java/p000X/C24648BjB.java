package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* renamed from: X.BjB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24648BjB extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public EB5 A02;
    public User A03;
    public Long A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC34131dQ enumC34131dQ;
        MigColorScheme migColorScheme;
        C29X c29xA0W;
        int i;
        C24750yX.A0G(c479229a, 0);
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("back_button_fade_animation_key");
        AbstractC165607oQ.A1R(c51932RwA0P, 180);
        c51932RwA0P.A01(0.0f);
        C2S1.A00(c479229a, c51932RwA0P);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A0C, 0.0f, 1));
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0X = AbstractC22362AkN.A0X(c29xA0d, AbstractC22353AkE.A0n(0, jA06), 0, jA06);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A05) {
            FbUserSession fbUserSession = this.A00;
            User user = this.A03;
            C41681s6 c41681s62 = c2h4A0V.A00;
            C53402Zq c53402ZqA0g = AbstractC22354AkF.A0g(fbUserSession, c41681s62);
            c53402ZqA0g.A2S(user.A0n);
            c53402ZqA0g.A2R(this.A01);
            c53402ZqA0g.A2Q(AbstractC53282Ze.A06);
            C28u c28u = C28u.CENTER;
            c53402ZqA0g.A1o(c28u);
            c53402ZqA0g.A01.A03 = AbstractC165607oQ.A0b(C29978E3t.A00(user, this, 38));
            AbstractC22354AkF.A1N(c2h4A0V, c53402ZqA0g);
            float f = ((((r1.widthPixels / AbstractC22358AkJ.A0J(c41681s62).density) - 32.0f) - 144.0f) - 6.0f) - 6.0f;
            C2H1 c2h1 = null;
            C29X c29xA0d2 = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
            long jA03 = AbstractC165617oR.A03();
            Integer num = C0RG.A09;
            C29X c29xA00 = C61682qx.A00(c29xA0d2, num, 0, jA03);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            long jA04 = AbstractC22352AkD.A04(f);
            Integer num2 = C0RG.A0j;
            C29X c29xA002 = C61682qx.A00(null, num2, 0, jA04);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V3, 0);
            c2heA0p.A1o(c28u);
            c2heA0p.A2q(AbstractC22353AkE.A0z(user));
            MigColorScheme migColorScheme2 = this.A01;
            c2heA0p.A2p(migColorScheme2);
            c2heA0p.A2b();
            c2heA0p.A2U();
            c2heA0p.A0w(2.0f);
            c2heA0p.A2g(1);
            AbstractC165617oR.A1S(c2heA0p, C29978E3t.A00(user, this, 37));
            AbstractC165627oS.A1H(c2heA0p.A2N(), c41681s63, c2h4A0V3, c2h4A0V2, c29xA002);
            Long l = this.A04;
            if (l != null) {
                long jLongValue = l.longValue();
                C78543ks c78543ksA0O = AbstractC22358AkJ.A0O();
                String strA0y = AbstractC22354AkF.A0y(c78543ksA0O, C0RG.A0z, jLongValue);
                C29X c29xA0g = AbstractC22362AkN.A0g(AbstractC165637oT.A0U(AbstractC22362AkN.A0b(AbstractC165637oT.A0O(C61692qy.A01(null, C0RG.A00, c28u, 1), num, 8.0d, 0), EnumC49692Gu.A06, num2, 0), AbstractC22354AkF.A0y(c78543ksA0O, C0RG.A10, jLongValue), 0), C0RG.A0u, true);
                C29T c29t = C29T.A02;
                c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA0g, null, EnumC49722Gy.A04, C29V.A0B, null, c29t, migColorScheme2, null, strA0y, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
            }
            AbstractC22359AkK.A1J(c2h1, c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A2l;
            MigColorScheme migColorScheme3 = this.A01;
            Integer num3 = C0RG.A08;
            C29X c29xA01 = C61692qy.A01(null, num3, "notes_self_consumption_more_options", 2);
            C22663ApP c22663ApPA01 = C22663ApP.A01(this, 32);
            Integer num4 = C0RG.A1G;
            c2h4A0V.A00(new C24959BoC(enumC34131dQ2, C61692qy.A01(c29xA01, num4, c22663ApPA01, 2), migColorScheme3, AbstractC480029j.A08(c2h4A0V, 2132029290)));
            enumC34131dQ = EnumC34131dQ.A2J;
            migColorScheme = this.A01;
            c29xA0W = C61692qy.A01(C61692qy.A01(null, num3, "notes_self_consumption_close", 2), num4, C22663ApP.A01(this, 31), 2);
            i = 2132029288;
        } else {
            enumC34131dQ = EnumC34131dQ.A0h;
            migColorScheme = this.A01;
            c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(AbstractC165627oS.A0X(c2h4A0V.A00, null, EnumC51922Rv.LOCAL, "back_button_fade_animation_key"), C0RG.A08, "notes_self_consumption_back", 2), C22663ApP.A01(this, 30), 2);
            i = 2132029287;
        }
        return AbstractC165617oR.A0J(new C24959BoC(enumC34131dQ, c29xA0W, migColorScheme, AbstractC480029j.A08(c2h4A0V, i)), c41681s6, c2h4A0V, c29xA0X);
    }
}
