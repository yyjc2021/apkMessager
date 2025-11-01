package p000X;

import android.net.Uri;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BiG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24591BiG extends C1H4 {
    public int A00;
    public Uri A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C26791Cjc A04;
    public MigColorScheme A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Uri uriA0H;
        int iA02 = AbstractC22360AkL.A0K(c479229a, 0).A02(EnumC34141dR.A2n);
        C29Y c29y = C29X.A02;
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165637oT.A0V(C0RG.A00, AbstractC165607oQ.A0f(this.A05.BHB()), 2), C29820Dz1.A00, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A03;
        Uri uri = this.A01;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49302Fg c49302FgA2N = null;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C57392hg c57392hgA05 = C56852gf.A05(c41681s63);
        c57392hgA05.A2Q(AbstractC53282Ze.A00);
        c57392hgA05.A2R(this.A05);
        if (uri == null) {
            uriA0H = AbstractC93734aB.A0H("");
            C24750yX.A0C(uriA0H);
        } else {
            uriA0H = uri;
        }
        c57392hgA05.A2P(uriA0H);
        c57392hgA05.A01.A04 = EnumC53302Zg.ROUND_RECT;
        c57392hgA05.A0G();
        c57392hgA05.A0u(56.0f);
        c57392hgA05.A0p(140.0f);
        c57392hgA05.A0a(140.0f);
        AbstractC165617oR.A1L(c57392hgA05, new C22732Aqe(26, c2h4A0V2, this, fbUserSession));
        c2h4A0V2.A00(c57392hgA05.A2N());
        if (uri == null) {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s63, 0);
            c49312FhA05.A2R(iA02);
            c49312FhA05.A0p(72.0f);
            c49312FhA05.A0a(72.0f);
            c49312FhA05.A0G();
            c49312FhA05.A2T(ImageView.ScaleType.FIT_XY);
            c49312FhA05.A0R();
            AbstractC165617oR.A1L(c49312FhA05, new C22732Aqe(27, c2h4A0V2, this, fbUserSession));
            c49302FgA2N = c49312FhA05.A2N();
        }
        c2h4A0V2.A00(c49302FgA2N);
        c2h4A0V.A00(C2H5.A04(c41681s62, c2h4A0V2));
        String strA08 = AbstractC480029j.A08(c2h4A0V, this.A00);
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2p(this.A05);
        c2heA05.A2q(strA08);
        c2heA05.A2S();
        AbstractC165617oR.A1B(c2heA05, EnumC45451zD.A08);
        c2heA05.A2b();
        AbstractC22352AkD.A1N(c2heA05);
        AbstractC22361AkM.A1H(c2h4A0V, c2heA05, new C22732Aqe(28, c2h4A0V, this, fbUserSession));
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0W);
    }
}
