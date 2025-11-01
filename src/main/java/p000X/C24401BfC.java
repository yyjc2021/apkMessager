package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;

/* renamed from: X.BfC */
/* loaded from: classes6.dex */
public final class C24401BfC extends C1H4 {
    public FbUserSession A00;
    public EAG A01;
    public BQI A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        ImmutableList immutableListA0c;
        C29T c29t;
        AnonymousClass271 anonymousClass271A0W;
        Uri uriA04;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C6G4 c6g4A05 = C6G3.A05(c41681s6A0N);
        C29Y c29y = C29X.A02;
        long jA07 = AbstractC22359AkK.A07();
        long jA00 = AbstractC480029j.A00(c479229a);
        Integer num = C0RG.A06;
        C29X c29xA0W = AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(num, 0, jA00), 0, jA07);
        C28u c28u = C28u.CENTER;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        FbUserSession fbUserSession = this.A00;
        C51182Of c51182Of = (C51182Of) C272118f.A01(16782);
        C51162Od c51162Od = new C51162Od();
        c51162Od.A03 = c51182Of;
        c51162Od.A01(EnumC51172Oe.A0T);
        String str = this.A02.A05;
        if (str == null) {
            str = "";
        }
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 == null || (immutableListA0c = ImmutableList.m411of((Object) uriA04)) == null) {
            immutableListA0c = C18N.A0c();
        }
        c51162Od.A06 = immutableListA0c;
        C53292Zf c53292Zf = AbstractC53282Ze.A0B;
        C24750yX.A0D(c53292Zf);
        C51332Ox c51332OxA00 = c51162Od.A00();
        MigColorScheme migColorScheme = this.A03;
        Integer num2 = C0RG.A00;
        C29X c29xA0P = AbstractC165647oU.A0P(C61692qy.A01(null, num2, c28u, 1), num2, 0, AbstractC22357AkI.A07());
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(new C53312Zh(fbUserSession, c29xA0P, c53292Zf, enumC53302Zg, enumC53302Zg, migColorScheme, c51332OxA00, null, null, null), c2h4A0V);
        C2HE c2heA05 = C2H9.A05(c41681s6A0M, 0);
        c2heA05.A2q(this.A02.A04);
        c2heA05.A2p(this.A03);
        AbstractC22352AkD.A1O(c2heA05);
        c2heA05.A2U();
        c2heA05.A2Q();
        AbstractC165617oR.A1D(c2heA05, EnumC45451zD.A05);
        EnumC45451zD enumC45451zD = EnumC45451zD.A09;
        AbstractC165617oR.A1B(c2heA05, enumC45451zD);
        c2heA05.A2g(1);
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        BQI bqi = this.A02;
        if (bqi.A06.length() > 0) {
            String str2 = bqi.A03;
            C2HE c2heA0X = AbstractC22364AkP.A0X(c2h4A0V);
            c2heA0X.A2q(str2);
            c2heA0X.A2p(this.A03);
            c29t = C29T.A0A;
            c2heA0X.A2o(c29t);
            c2heA0X.A2V();
            c2heA0X.A2Q();
            AbstractC165617oR.A1B(c2heA0X, enumC45451zD);
            c2heA0X.A2g(1);
            C2H9 c2h9A2N = c2heA0X.A2N();
            if (C18O.A1Y(bqi.A02, true)) {
                Drawable drawableA0A = AbstractC93754aD.A0O().A0A(EnumC34131dQ.A0x, this.A03.BMz());
                int iApplyDimension = (int) TypedValue.applyDimension(1, 15.0f, AbstractC93754aD.A0E().getDisplayMetrics());
                drawableA0A.setBounds(0, 0, iApplyDimension, iApplyDimension);
                C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA0A, c41681s6A0M, 0);
                c49312FhA0g.A0p(16.0f);
                c49312FhA0g.A0a(16.0f);
                AbstractC165617oR.A1D(c49312FhA0g, enumC45451zD);
                C29X c29xA0c = AbstractC22362AkN.A0c(null, EnumC45451zD.A04, num, 0);
                C2H4 c2h4A0O = AbstractC22360AkL.A0O(c2h9A2N, c41681s6A0M);
                AbstractC165607oQ.A1Q(c2h4A0O, c49312FhA0g);
                anonymousClass271A0W = C2H5.A0Z(c41681s6A0M, c2h4A0O, c29xA0c);
            } else {
                C29X c29xA00 = C61682qx.A00(null, num, 0, AbstractC22359AkK.A06());
                C41681s6 c41681s6AgU = c2h4A0V.AgU();
                anonymousClass271A0W = C2H5.A0W(c41681s6AgU, AbstractC22360AkL.A0O(c2h9A2N, c41681s6AgU), c29xA00);
            }
        } else {
            String strA0r = AbstractC93744aC.A0r(C18N.A0w(C18O.A0w(bqi.A03, "\u00b7", 0), 0));
            C2HE c2heA0X2 = AbstractC22364AkP.A0X(c2h4A0V);
            c2heA0X2.A2q(strA0r);
            c2heA0X2.A2p(this.A03);
            c29t = C29T.A0A;
            c2heA0X2.A2o(c29t);
            c2heA0X2.A2V();
            c2heA0X2.A2Q();
            AbstractC165617oR.A1B(c2heA0X2, enumC45451zD);
            c2heA0X2.A2g(1);
            C2H9 c2h9A2N2 = c2heA0X2.A2N();
            C29X c29xA002 = C61682qx.A00(null, num, 0, AbstractC22359AkK.A06());
            C41681s6 c41681s6AgU2 = c2h4A0V.AgU();
            anonymousClass271A0W = C2H5.A0W(c41681s6AgU2, AbstractC22360AkL.A0O(c2h9A2N2, c41681s6AgU2), c29xA002);
        }
        c2h4A0V.A00(anonymousClass271A0W);
        BQI bqi2 = this.A02;
        String strA0r2 = bqi2.A06;
        if (strA0r2.length() <= 0) {
            strA0r2 = AbstractC93744aC.A0r(C18N.A0w(C18O.A0w(bqi2.A03, "\u00b7", 0), 1));
        }
        C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6A0M, strA0r2, 0);
        c2heA0f.A2p(this.A03);
        c2heA0f.A2o(c29t);
        c2heA0f.A2V();
        c2heA0f.A2Q();
        AbstractC165617oR.A1D(c2heA0f, enumC45451zD);
        AbstractC165617oR.A1B(c2heA0f, EnumC45451zD.A07);
        c2heA0f.A2g(1);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0f);
        C29X c29xA0M = AbstractC22363AkO.A0M(null, EnumC45451zD.A04, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0M);
        C114035Wo c114035WoA06 = C114025Wn.A06(c2h4A0V2.A00);
        c114035WoA06.A2Q(this.A00);
        c114035WoA06.A2T(AbstractC480029j.A08(c2h4A0V2, 2132033682));
        c114035WoA06.A2R(this.A03);
        c114035WoA06.A01.A00 = ((AbstractC88894Cm) c114035WoA06).A02.A05(C01882._name_removed__res_0x7f190015);
        AbstractC165617oR.A1L(c114035WoA06, C22404Al4.A0B(this, 14));
        AbstractC165627oS.A1I(c114035WoA06.A2N(), c41681s6A0M, c2h4A0V2, c2h4A0V, c29xA0M);
        c6g4A05.A2d(C2H5.A0B(c41681s6A0N, c2h4A0V, c29xA0W));
        c6g4A05.A0p(140.0f);
        c6g4A05.A0a(190.0f);
        MigColorScheme migColorScheme2 = this.A03;
        AbstractC22355AkG.A1Q(c6g4A05, migColorScheme2);
        c6g4A05.A2X(migColorScheme2.BHB());
        c6g4A05.A2i(false);
        c6g4A05.A2Y(2132344837);
        AbstractC165617oR.A1L(c6g4A05, C22404Al4.A0B(this, 15));
        return c6g4A05.A2N();
    }
}
