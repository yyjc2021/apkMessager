package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BkC */
/* loaded from: classes6.dex */
public final class C24711BkC extends C1H4 {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public FbUserSession A04;
    public C29X A05;
    public InterfaceC22548AnS A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0Y;
        C24750yX.A0G(c479229a, 0);
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C187248rS(this, 11), AnonymousClass001.A1Z(this.A02));
        C41681s6 c41681s6 = c479229a.A06;
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A17(2132033488);
        c2ggA05.A1K(C01882._name_removed__res_0x7f190043);
        c2ggA05.A0b(this.A00);
        c2ggA05.A2S(this.A01);
        InterfaceC22548AnS interfaceC22548AnS = this.A06;
        c2ggA05.A2P(interfaceC22548AnS != null ? interfaceC22548AnS.CsH(C0RG.A0Q) : AbstractC22353AkE.A03(AbstractC480329m.A00(c479229a), EnumC41571rt.A1A));
        c2ggA05.A1P(C01882._name_removed__res_0x7f19000d);
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        int i = this.A03;
        if (i == 0) {
            AbstractC49322Fi.A00(c2ggA05, this.A05);
            c1gbA0Y = AbstractC22352AkD.A0E(c2ggA05);
            C24750yX.A0F(c1gbA0Y);
        } else {
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(AbstractC93754aD.A0S(C0RG.A01, 100.0f, 0), C0RG.A00, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190043)).A00(this.A05);
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            AbstractC165617oR.A17(c2ggA05, c2h4A0V);
            C2IM c2imA05 = C2IK.A05(c2h4A0V.A00, 0);
            c2imA05.A0R();
            c2imA05.A13(0.0f);
            c2imA05.A1v(AnonymousClass277.RIGHT, 0.0f);
            c2imA05.A1Q(drawable);
            c2imA05.A34(i <= 9 ? String.valueOf(i) : AbstractC22355AkG.A0t(c2h4A0V, 9, 2132025324));
            c2imA05.A2o(-1);
            c2imA05.A2i(12.0f);
            c2imA05.A1P(2132344911);
            c1gbA0Y = AbstractC165607oQ.A0Y(c2imA05.A2N(), c41681s6, c2h4A0V, c29xA00);
        }
        return AbstractC22352AkD.A0V(c1gbA0Y, null, c03rArrA1R);
    }
}
