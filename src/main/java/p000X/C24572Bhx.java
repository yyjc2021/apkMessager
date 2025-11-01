package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bhx */
/* loaded from: classes6.dex */
public final class C24572Bhx extends C1H4 {
    public C2ON A00;
    public FbUserSession A01;
    public BSV A02;
    public CZN A03;
    public C27213Cqi A04;
    public MigColorScheme A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA2N;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C1GB c1gbA2N2 = null;
        C29X c29xA0J = AbstractC22363AkO.A0J(AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num, zA1b ? 1 : 0)), EnumC45451zD.A03, zA1b ? 1 : 0);
        C27213Cqi c27213Cqi = this.A04;
        if (c27213Cqi != null) {
            c29xA0J = AbstractC22362AkN.A0K(c29xA0J, 0.0d, zA1b ? 1 : 0);
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        BSV bsv = this.A02;
        String str = bsv.A04;
        if (c27213Cqi != null) {
            C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
            Integer num2 = c27213Cqi.A00;
            c1gbA2N = new C9NZ(c29xA00, C29W.A08, str, c27213Cqi.A02, num2, 1, true);
        } else {
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, zA1b ? 1 : 0);
            c2heA0p.A2p(this.A05);
            c2heA0p.A2q(str);
            c2heA0p.A2b();
            c2heA0p.A2V();
            c2heA0p.A2g(1);
            c1gbA2N = c2heA0p.A2N();
        }
        c2h4A0V.A00(c1gbA2N);
        if (bsv.A06) {
            C273418w c273418wA00 = C273318u.A00(82349);
            if (c27213Cqi != null) {
                C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22361AkM.A0P(null, new C29972E3n(38, c273418wA00, fbUserSession, this)), C0RG.A0Y, new C29972E3n(39, c273418wA00, fbUserSession, this));
                C41681s6 c41681s62 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132018196);
                Integer num3 = c27213Cqi.A01;
                Integer num4 = C0RG.A0a;
                c1gbA2N2 = AbstractC165617oR.A0J(new C9NZ(C61692qy.A01(AbstractC22361AkM.A0I(null), num, C28u.FLEX_END, 1), C29W.A07, strA08, num3, num4, 1, true), c41681s62, c2h4A0V2, c29xA0Y);
            } else {
                C2HE c2heA0p2 = AbstractC165607oQ.A0p(c2h4A0V, zA1b ? 1 : 0);
                c2heA0p2.A2p(this.A05);
                AbstractC165607oQ.A1S(c2heA0p2, c2h4A0V, 2132018196);
                c2heA0p2.A2b();
                c2heA0p2.A2g(1);
                c2heA0p2.A2O(Layout.Alignment.ALIGN_OPPOSITE);
                c2heA0p2.A0H();
                c2heA0p2.A2R();
                AbstractC22352AkD.A1N(c2heA0p2);
                AbstractC165617oR.A1S(c2heA0p2, new C29972E3n(40, c273418wA00, fbUserSession, this));
                c2heA0p2.A1d(AbstractC165607oQ.A0b(new C29972E3n(41, c273418wA00, fbUserSession, this)));
                c1gbA2N2 = c2heA0p2.A2N();
            }
        }
        c2h4A0V.A00(c1gbA2N2);
        return C2H5.A0b(c41681s6, c2h4A0V, c29xA0J);
    }
}
