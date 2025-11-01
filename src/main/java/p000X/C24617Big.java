package p000X;

import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;

/* renamed from: X.Big */
/* loaded from: classes6.dex */
public final class C24617Big extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public InterfaceC30146EAg A02;
    public MigColorScheme A03;
    public User A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Uri uriA04;
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        User user = this.A04;
        PicSquare picSquareA04 = user.A04();
        String strA06 = picSquareA04 != null ? picSquareA04.A01(852).url : user.A06();
        D9f d9fA0T = AbstractC22359AkK.A0T();
        MigColorScheme migColorScheme = this.A03;
        int iA03 = d9fA0T.A03(COA.A0x, migColorScheme);
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C29959E3a(this, 28));
        if (strA06 == null) {
            uriA04 = null;
        } else {
            try {
                uriA04 = C0C4.A04(strA06);
            } catch (SecurityException | UnsupportedOperationException unused) {
                uriA04 = null;
            }
        }
        C28u c28u = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC22362AkN.A0J(null, 20.0d, 0);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(c29xA0J, num, c2gd, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC25949CKv enumC25949CKv = EnumC25949CKv.WRAP;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Integer num2 = C0RG.A01;
        C29X c29xA012 = C61692qy.A01(C61672qw.A00(null, num2, 6.0f, 2), num, C2GD.RELATIVE, 1);
        Integer num3 = C0RG.A15;
        C29X c29xA00 = C61672qw.A00(C61672qw.A00(C61672qw.A00(c29xA012, num3, 15.0f, 0), C0RG.A02, 2.0f, 0), C0RG.A0B, 5.0f, 0);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V3, 0);
        c49312FhA0V.A2R(iA03);
        c49312FhA0V.A0a(300.0f);
        c49312FhA0V.A0p(400.0f);
        c49312FhA0V.A2T(ImageView.ScaleType.FIT_XY);
        AbstractC165627oS.A1I(c49312FhA0V.A2N(), c41681s63, c2h4A0V3, c2h4A0V2, c29xA00);
        C29X c29xA002 = C61672qw.A00(C61672qw.A00(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0q(num2, -6.0f, 2), num, c2gd, 1), num3, -15.0f, 0), C0RG.A1G, -5.0f, 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V4);
        C53G c53gA0P = AbstractC165627oS.A0P();
        float fA01 = AbstractC480329m.A01(c2h4A0V4).A01(12.0f);
        AbstractC22358AkJ.A19(c53eA0L, c53gA0P, C53U.A01(fA01, fA01, fA01, fA01));
        c53eA0L.A0a(284.0f);
        c53eA0L.A0p(165.0f);
        c53eA0L.A0H();
        c53eA0L.A2P(uriA04);
        c53eA0L.A1a(c49332FjA0b);
        AbstractC22356AkH.A1B(c53eA0L, c2h4A0V4);
        AbstractC165627oS.A1I(new C25044BpZ(this.A01, c45761zkA0K, c49332FjA0b, CLA.A02, migColorScheme, 10, 0), c41681s63, c2h4A0V4, c2h4A0V2, c29xA002);
        c2h4A0V.A00(C2H5.A0g(c41681s62, c2h4A0V2, null, null, null, c28u, enumC49622Gn, enumC25949CKv, false));
        C29X c29xA0G = AbstractC22362AkN.A0G(null, 10.0d, 0);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s64 = c2h4A0V5.A00;
        C2HE c2heA05 = C2H9.A05(c41681s64, 0);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V5, 2132027272);
        c2heA05.A2Q();
        c2heA05.A2T();
        c2heA05.A2p(migColorScheme);
        c2heA05.A2a();
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s64, c2h4A0V5, c2heA05, 0);
        AbstractC165607oQ.A1S(c2heA0e, c2h4A0V5, 2132027264);
        c2heA0e.A2Q();
        c2heA0e.A2T();
        c2heA0e.A2p(migColorScheme);
        c2heA0e.A2Z();
        c2heA0e.A0s(3.0f);
        C2HE c2heA0e2 = AbstractC22360AkL.A0e(c41681s64, c2h4A0V5, c2heA0e, 0);
        AbstractC165607oQ.A1S(c2heA0e2, c2h4A0V5, 2132027265);
        c2heA0e2.A2Q();
        c2heA0e2.A2T();
        c2heA0e2.A2p(migColorScheme);
        c2heA0e2.A2Z();
        AbstractC93744aC.A1H(c2h4A0V5, c2heA0e2);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s64);
        c24067BZoA05.A2P(2132027268);
        c24067BZoA05.A17(2132027269);
        c24067BZoA05.A2R(migColorScheme);
        c24067BZoA05.A0a(53.0f);
        c24067BZoA05.A0h(320.0f);
        c24067BZoA05.A0s(20.0f);
        c24067BZoA05.A0r(8.0f);
        AbstractC165617oR.A1L(c24067BZoA05, new C29959E3a(this, 26));
        c2h4A0V5.A00(c24067BZoA05.A2N());
        if (this.A05) {
            C22978Aup c22978AupA05 = C22977Auo.A05(c41681s64);
            c22978AupA05.A2P(2132027371);
            c22978AupA05.A17(2132027372);
            c22978AupA05.A2Q(migColorScheme);
            AbstractC165617oR.A1L(c22978AupA05, new C29959E3a(this, 27));
            c2h4A0V5.A00(c22978AupA05.A2N());
        }
        return AbstractC165607oQ.A0a(C2H5.A0B(c41681s62, c2h4A0V5, c29xA0G), c41681s6, c2h4A0V, c29xA01);
    }
}
