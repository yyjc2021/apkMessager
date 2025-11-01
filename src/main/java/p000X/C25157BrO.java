package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.BrO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25157BrO extends C1H4 {
    public final BQW A00;
    public final C27440Cv9 A01;
    public final MigColorScheme A02;
    public final FbUserSession A03;

    public C25157BrO(FbUserSession fbUserSession, BQW bqw, C27440Cv9 c27440Cv9, MigColorScheme migColorScheme) {
        AbstractC93764aE.A0k(1, fbUserSession, migColorScheme, c27440Cv9);
        this.A03 = fbUserSession;
        this.A00 = bqw;
        this.A02 = migColorScheme;
        this.A01 = c27440Cv9;
    }

    public static final void A05(C25157BrO c25157BrO) {
        C27440Cv9 c27440Cv9 = c25157BrO.A01;
        long j = c25157BrO.A00.A03;
        B4G b4g = c27440Cv9.A00;
        C2BR c2br = (C2BR) AbstractC165617oR.A0l(b4g, 66826);
        FbUserSession fbUserSession = b4g.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c2br.A00(b4g.requireContext(), fbUserSession, AbstractC93744aC.A0P(j)).A02(new DM3(b4g, 0));
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Uri uriA04;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C26u c26uA01 = C26D.A01(c41681s6A0N, null, 0);
        C28u c28u = C28u.CENTER;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C26u c26uA012 = C26D.A01(c41681s6A0N, null, 0);
        MigColorScheme migColorScheme = this.A02;
        C57392hg c57392hgA05 = C56852gf.A05(c41681s6A0N);
        c57392hgA05.A2Q(AbstractC53282Ze.A0A);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        AbstractC165617oR.A1E(c57392hgA05, enumC45451zD);
        c57392hgA05.A2R(migColorScheme);
        BQW bqw = this.A00;
        Uri uriA042 = null;
        try {
            uriA042 = C0C4.A04(bqw.A07);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        String str = bqw.A06;
        if (str != null) {
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused2) {
                uriA04 = null;
            }
        } else {
            uriA04 = null;
        }
        c57392hgA05.A2S(AbstractC93734aB.A1E(new Uri[]{uriA042, uriA04}));
        C56852gf c56852gfA2N = c57392hgA05.A2N();
        C29Y c29y = C29X.A02;
        C29X c29xA0W = AbstractC22360AkL.A0W(null, C29964E3f.A00(this, 47), 2);
        C41681s6 c41681s6 = c2h4A0V.A00;
        c26uA012.A2P(C2H5.A0Y(c41681s6, AbstractC22360AkL.A0O(c56852gfA2N, c41681s6), c29xA0W));
        c26uA012.A0F();
        c26uA012.A0Z(0.0f);
        c2h4A0V.A00(c26uA012.A00);
        C26u c26uA013 = C26D.A01(c41681s6A0N, null, 0);
        c26uA013.A1o(c28u);
        c26uA013.A0K();
        C2HE c2heA05 = C2H9.A05(c41681s6A0N, 0);
        AbstractC22358AkJ.A1U(c2heA05, bqw.A09);
        c2heA05.A2p(migColorScheme);
        AbstractC165607oQ.A1L(c26uA013, c2heA05);
        String str2 = bqw.A05;
        Context contextA00 = C41681s6.A00(c41681s6A0N);
        String string = contextA00.getString(2132020015);
        if (string == null) {
            string = "";
        }
        Spanned spannedFromHtml = Html.fromHtml(string);
        C24750yX.A0C(spannedFromHtml);
        C0DK c0dkA0H = AbstractC165637oT.A0H(contextA00);
        AbstractC165617oR.A15(c0dkA0H, spannedFromHtml, migColorScheme, 18);
        c0dkA0H.A06(new C23028Avh(this, 3), "[[link]]", str2, 18);
        SpannableString spannableStringA00 = c0dkA0H.A00();
        C2HE c2heA052 = C2H9.A05(c41681s6A0N, 0);
        AbstractC165627oS.A1O(c2heA052, spannableStringA00);
        c2heA052.A2p(migColorScheme);
        AbstractC93744aC.A1E(c2heA052, EnumC45451zD.A09);
        AbstractC165607oQ.A1L(c26uA013, c2heA052);
        c2h4A0V.A00(c26uA013.A00);
        c26uA01.A2P(C2H5.A0k(c41681s6A0N, c2h4A0V, null, c28u, c28u, null));
        C2HE c2heA053 = C2H9.A05(c41681s6A0N, 0);
        AbstractC165627oS.A1O(c2heA053, bqw.A08);
        c2heA053.A2p(migColorScheme);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A06;
        AbstractC93744aC.A1E(c2heA053, enumC45451zD2);
        AbstractC165607oQ.A1L(c26uA01, c2heA053);
        C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6A0N);
        c22765ArHA05.A2P(2132020018);
        c22765ArHA05.A2R(migColorScheme);
        c22765ArHA05.A0K();
        c22765ArHA05.A0X(0.0f);
        C22766ArI c22766ArIA06 = C22765ArH.A06(DFG.A00(this, 71), c22765ArHA05);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6A0N);
        c24067BZoA05.A2P(2132020016);
        c24067BZoA05.A2R(migColorScheme);
        c24067BZoA05.A0K();
        c24067BZoA05.A0X(0.0f);
        C25457Bwv c25457BwvA06 = C24067BZo.A06(DFG.A00(this, 70), c24067BZoA05);
        C24750yX.A0C(c25457BwvA06);
        List listA1H = AbstractC16250gj.A1H(c22766ArIA06, c25457BwvA06);
        C83P c83pA05 = C83O.A05(c41681s6A0N);
        c83pA05.A2S(listA1H);
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A05;
        c83pA05.A2P(AbstractC165607oQ.A02(enumC45451zD3));
        c83pA05.A2R(AbstractC165607oQ.A02(enumC45451zD3));
        AbstractC93744aC.A1E(c83pA05, enumC45451zD2);
        c83pA05.A0T();
        c83pA05.A01.A05 = true;
        c26uA01.A2P(c83pA05.A2N());
        EnumC45451zD enumC45451zD4 = EnumC45451zD.A03;
        c26uA01.A2P(new C22721AqR(AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0m(0, C18O.A05(enumC45451zD4)), 0, C18O.A05(enumC45451zD4)), migColorScheme, 0));
        AbstractC22355AkG.A1F(c26uA01, enumC45451zD);
        return c26uA01.A00;
    }
}
