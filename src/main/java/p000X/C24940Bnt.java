package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Bnt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24940Bnt extends C1H4 {
    public FbUserSession A00;
    public C26792Cjd A01;
    public MigColorScheme A02;
    public boolean A03;

    private final AnonymousClass271 A05(FbUserSession fbUserSession, C2H4 c2h4, Integer num) {
        EnumC34131dQ enumC34131dQ;
        int i;
        CharSequence charSequenceA08;
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            enumC34131dQ = EnumC34131dQ.A30;
        } else if (iIntValue == 2) {
            enumC34131dQ = EnumC34131dQ.A6q;
        } else if (iIntValue == 3) {
            enumC34131dQ = EnumC34131dQ.A4M;
        } else if (iIntValue != 1) {
            if (iIntValue != 4) {
                throw C18N.A16();
            }
            enumC34131dQ = EnumC34131dQ.A30;
        } else {
            enumC34131dQ = EnumC34131dQ.A4s;
        }
        MigColorScheme migColorScheme = this.A02;
        Drawable drawableA0A = c45761zkA0O.A0A(enumC34131dQ, migColorScheme.B2r());
        C41681s6 c41681s6 = c2h4.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C24750yX.A0F(drawableA0A);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0G, 0, AbstractC480029j.A01(c2h4A0V));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA0A, c41681s62, 0);
        c49312FhA0g.A2Q();
        c49312FhA0g.A2P();
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(AbstractC22354AkF.A0e(c29xA00, c49312FhA0g), c41681s62, c2h4A0V);
        C41681s6 c41681s63 = c2h4A0P.A00;
        if (iIntValue == 0) {
            i = 2132020368;
        } else if (iIntValue == 2) {
            i = 2132020366;
        } else {
            if (iIntValue == 3) {
                MigColorScheme migColorScheme2 = this.A02;
                String strA08 = AbstractC480029j.A08(c2h4A0P, 2132020369);
                String strA082 = AbstractC480029j.A08(c2h4A0P, 2132020370);
                C0DK c0dkA0H = AbstractC165637oT.A0H(AbstractC480329m.A00(c2h4A0P));
                AbstractC165617oR.A15(c0dkA0H, strA08, migColorScheme2, 18);
                c0dkA0H.A06(new C22580Anz(c2h4A0P, fbUserSession, 7), "[[link]]", strA082, 18);
                charSequenceA08 = c0dkA0H.A00();
                C2HE c2heA05 = C2H9.A05(c41681s63, 0);
                AbstractC22358AkJ.A1P(c2heA05, charSequenceA08);
                c2heA05.A2p(migColorScheme);
                c2heA05.A1z(AnonymousClass277.TOP, C01882._name_removed__res_0x7f19001f);
                c2heA05.A1z(AnonymousClass277.END, C01882._name_removed__res_0x7f19001b);
                c2heA05.A1M(C01882._name_removed__res_0x7f19000d);
                AbstractC165627oS.A1G(c2heA05.A2N(), c41681s62, c2h4A0P, c2h4A0V);
                return C2H5.A0T(c41681s6, c2h4A0V);
            }
            if (iIntValue == 1) {
                i = 2132020371;
            } else {
                if (iIntValue != 4) {
                    throw C18N.A16();
                }
                i = 2132020372;
            }
        }
        charSequenceA08 = AbstractC480029j.A08(c2h4A0P, i);
        C2HE c2heA052 = C2H9.A05(c41681s63, 0);
        AbstractC22358AkJ.A1P(c2heA052, charSequenceA08);
        c2heA052.A2p(migColorScheme);
        c2heA052.A1z(AnonymousClass277.TOP, C01882._name_removed__res_0x7f19001f);
        c2heA052.A1z(AnonymousClass277.END, C01882._name_removed__res_0x7f19001b);
        c2heA052.A1M(C01882._name_removed__res_0x7f19000d);
        AbstractC165627oS.A1G(c2heA052.A2N(), c41681s62, c2h4A0P, c2h4A0V);
        return C2H5.A0T(c41681s6, c2h4A0V);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
        FbUserSession fbUserSession = this.A00;
        c22724AqUA0a.A02(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "who_can_see_this_community_sheet", "who_can_see_this_community_rendered", "community_creation_sheet_guided", null, null));
        C41681s6 c41681s6 = c2h4A0V.A00;
        MigColorScheme migColorScheme = this.A02;
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2h(2132020374);
        c2heA05.A2D(true);
        c2heA05.A2Y();
        c2heA05.A2U();
        c2heA05.A2p(migColorScheme);
        c2heA05.A2Q();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c2heA05.A1z(anonymousClass277, C01882._name_removed__res_0x7f19000d);
        c2heA05.A1L(C01882._name_removed__res_0x7f190092);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        c2heA05.A1z(anonymousClass2772, C01882._name_removed__res_0x7f19000d);
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        boolean z = this.A03;
        if (z) {
            c2h4A0V.A00(A05(fbUserSession, c2h4A0V, C0RG.A0Y));
            c2h4A0V.A00(A05(fbUserSession, c2h4A0V, C0RG.A01));
            c2h4A0V.A00(A05(fbUserSession, c2h4A0V, C0RG.A0C));
        } else {
            c2h4A0V.A00(A05(fbUserSession, c2h4A0V, C0RG.A00));
            c2h4A0V.A00(A05(fbUserSession, c2h4A0V, C0RG.A01));
            c2h4A0V.A00(A05(fbUserSession, c2h4A0V, C0RG.A0C));
            c2h4A0V.A00(A05(fbUserSession, c2h4A0V, C0RG.A0N));
        }
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c2h4A0V2.A00);
        c24067BZoA05.A2P(2132020367);
        c24067BZoA05.A0K();
        c24067BZoA05.A0X(0.0f);
        c24067BZoA05.A2R(migColorScheme);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.ALL;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1J(c24067BZoA05, enumC45451zD, anonymousClass2773);
        c24067BZoA05.A1z(anonymousClass277, C01882._name_removed__res_0x7f19000d);
        C29Y c29y = C29X.A02;
        C29971E3m c29971E3m = new C29971E3m(41, c22724AqUA0a, this);
        Integer num = C0RG.A1G;
        AbstractC22361AkM.A1D(c24067BZoA05, null, num, c29971E3m, 2);
        AbstractC22359AkK.A1I(c24067BZoA05.A2N(), c41681s6, c2h4A0V2, c2h4A0V);
        if (z) {
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
            C22978Aup c22978AupA05 = C22977Auo.A05(c2h4A0V3.A00);
            c22978AupA05.A2P(2132020373);
            c22978AupA05.A0K();
            c22978AupA05.A0X(0.0f);
            c22978AupA05.A2Q(migColorScheme);
            AbstractC165617oR.A1I(c22978AupA05, enumC45451zD);
            AbstractC165617oR.A1E(c22978AupA05, enumC45451zD);
            AbstractC165617oR.A1J(c22978AupA05, enumC45451zD, anonymousClass2772);
            AbstractC22361AkM.A1D(c22978AupA05, null, num, new C29971E3m(42, c2h4A0V3, this), 2);
            AbstractC22359AkK.A1I(c22978AupA05.A2N(), c41681s6, c2h4A0V3, c2h4A0V);
        }
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
